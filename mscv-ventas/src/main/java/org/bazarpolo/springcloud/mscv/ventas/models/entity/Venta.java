package org.bazarpolo.springcloud.mscv.ventas.models.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import org.bazarpolo.springcloud.mscv.ventas.models.Cliente;
import org.bazarpolo.springcloud.mscv.ventas.models.Empleado;
import org.bazarpolo.springcloud.mscv.ventas.models.Manualidad;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ventas")
public class Venta {

    // =========================
    // Campos persistentes
    // =========================
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long IdVenta;

    private Long idEmpleado;
    private Long idCliente;

    private double monto;
    private double montoAdelantado;

    @Enumerated(EnumType.STRING)
    private TipoVenta tipoVenta;

    private Estado estadoVenta;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "producto_id")
    private List<ProductoDetalle> detalles;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "venta_id")
    private List<ManualidadDetalle> manualidadDetalles;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime fecha;

    // =========================
    // Campos transitorios
    // =========================
    @Transient
    private Empleado empleado;

    @Transient
    private Cliente cliente;

    @Transient
    private List<Manualidad> manualidades;

    // =========================
    // Constructor
    // =========================
    public Venta() {
        this.detalles = new ArrayList<>();
        this.manualidadDetalles = new ArrayList<>();
        this.manualidades = new ArrayList<>();
    }

    // =========================
    // Getters y Setters
    // =========================
    public Long getIdVenta() {
        return IdVenta;
    }

    public void setIdVenta(Long idVenta) {
        IdVenta = idVenta;
    }

    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public double getMontoAdelantado() {
        return montoAdelantado;
    }

    public void setMontoAdelantado(double montoAdelantado) {
        this.montoAdelantado = montoAdelantado;
    }

    public TipoVenta getTipoVenta() {
        return tipoVenta;
    }

    public void setTipoVenta(TipoVenta tipoVenta) {
        this.tipoVenta = tipoVenta;
    }

    public Estado getEstadoVenta() {
        return estadoVenta;
    }

    public void setEstadoVenta(Estado estadoVenta) {
        this.estadoVenta = estadoVenta;
    }

    public List<ProductoDetalle> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<ProductoDetalle> detalles) {
        this.detalles = detalles;
    }

    public List<ManualidadDetalle> getManualidadDetalles() {
        return manualidadDetalles;
    }

    public void setManualidadDetalles(List<ManualidadDetalle> manualidadDetalles) {
        this.manualidadDetalles = manualidadDetalles;
    }

    // Mantengo este setter con el nombre original por compatibilidad
    public void setManualidadDetalle(List<ManualidadDetalle> manualidadDetalles) {
        this.manualidadDetalles = manualidadDetalles;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Manualidad> getManualidades() {
        return manualidades;
    }

    public void setManualidades(List<Manualidad> manualidades) {
        this.manualidades = manualidades;
    }

    // =========================
    // Métodos de utilidad (detalles)
    // =========================
    public void addProductoDetalle(ProductoDetalle detalle) {
        detalles.add(detalle);
    }

    public void addManualidadDetalle(ManualidadDetalle manualidadDetalle) {
        manualidadDetalles.add(manualidadDetalle);
    }

    public void removeManualidadDetalle(ManualidadDetalle manualidadDetalle) {
        manualidadDetalles.remove(manualidadDetalle);
    }

    // =========================
    // Lógica de negocio
    // =========================
    public void calcularMontoTotal() {
        double montoTotal = 0;
        for (ProductoDetalle pd : detalles) {
            montoTotal += pd.getSubtotal();
        }
        for (ManualidadDetalle md : manualidadDetalles) {
            montoTotal += md.getSubtotal();
        }
        setMonto(montoTotal);
    }

    // =========================
    // Ciclo de vida JPA
    // =========================
    @PrePersist
    public void asignarFecha() {
        fecha = LocalDateTime.now(ZoneId.of("America/Lima"));
    }
}
