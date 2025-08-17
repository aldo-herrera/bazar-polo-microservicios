package org.bazarpolo.springcloud.msvc.compras.models.entity;

import jakarta.persistence.*;
import org.bazarpolo.springcloud.msvc.compras.models.Producto;
import org.bazarpolo.springcloud.msvc.compras.models.Proveedor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "compras")
public class Compra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_compra")
    private Long idCompra;
    @Column(name = "id_proveedor")
    private Long idProveedor;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_compra")
    private EstadoCompra estadoCompra;
    private double montoTotal;
    private LocalDateTime fechaRecepcion;
    @Column(unique = true)
    private LocalDateTime fechaRegistro;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "id_compra")
    private List<DetalleCompra> detalleCompras;
    @Transient
    private List<Producto> productos;
    @Transient
    private Proveedor proveedor;

    public Compra() {
        detalleCompras = new ArrayList<>();
        productos = new ArrayList<>();
    }

    public void addDetalleCompra(DetalleCompra detalleCompra) {
        detalleCompras.add(detalleCompra);
    }

    public void calcularMontoTotal() {
        double montoTotal = 0;
        for (DetalleCompra dc: detalleCompras) {
            montoTotal += dc.getSubtotal();
        }
        setMontoTotal(montoTotal);
    }

    public long getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(long idCompra) {
        this.idCompra = idCompra;
    }

    public Long getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(Long idProveedor) {
        this.idProveedor = idProveedor;
    }

    public EstadoCompra getEstadoCompra() {
        return estadoCompra;
    }

    public void setEstadoCompra(EstadoCompra estadoCompra) {
        this.estadoCompra = estadoCompra;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(double montoTotal) {
        this.montoTotal = montoTotal;
    }

    public LocalDateTime getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(LocalDateTime fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public List<DetalleCompra> getDetalleCompras() {
        return detalleCompras;
    }

    public void setDetalleCompras(List<DetalleCompra> detalleCompras) {
        this.detalleCompras = detalleCompras;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }
}
