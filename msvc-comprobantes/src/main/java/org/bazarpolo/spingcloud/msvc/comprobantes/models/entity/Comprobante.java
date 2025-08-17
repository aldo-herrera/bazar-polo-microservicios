package org.bazarpolo.spingcloud.msvc.comprobantes.models.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import org.bazarpolo.spingcloud.msvc.comprobantes.models.Empleado;
import org.bazarpolo.spingcloud.msvc.comprobantes.models.Venta;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.time.ZoneId;

@Entity
public class Comprobante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long IdComprobante;
    private Long IdEmpleado;
    @Column(unique = true)
    private Long IdVenta;
    @Enumerated(EnumType.STRING)
    private MetodoPago metodoPago;
    @Enumerated(EnumType.STRING)
    private TipoComprobante tipoComprobante;
    private String Observacion;
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime fecha;
    @PrePersist
    private void asignarFecha() {
        fecha = LocalDateTime.now(ZoneId.of("America/Lima"));
    }
    public Long getIdComprobante() {
        return IdComprobante;
    }
    @Transient
    private Empleado empleado;
    @Transient
    private Venta venta;
    public Long getIdEmpleado() {
        return IdEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        IdEmpleado = idEmpleado;
    }

    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public TipoComprobante getTipoComprobante() {
        return tipoComprobante;
    }

    public void setTipoComprobante(TipoComprobante tipoComprobante) {
        this.tipoComprobante = tipoComprobante;
    }

    public String getObservacion() {
        return Observacion;
    }

    public void setObservacion(String observacion) {
        Observacion = observacion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public Long getIdVenta() {
        return IdVenta;
    }

    public void setIdVenta(Long idVenta) {
        IdVenta = idVenta;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public Venta getVenta() {
        return venta;
    }

    public void setVenta(Venta venta) {
        this.venta = venta;
    }
}
