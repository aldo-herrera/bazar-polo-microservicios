package org.bazarpolo.springcloud.msvc.compras.models.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "detalle_compras", uniqueConstraints = @UniqueConstraint(columnNames = {"id_compra", "id_producto"}))
public class DetalleCompra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_venta")
    private Long idDetalleVenta;
    @Column(name = "id_producto")
    private Long idProducto;
    private int cantidad;
    private double subtotal;

    public void calcularSubtotal(double precioCompra) {
        double subtotal = cantidad * precioCompra;
        setSubtotal(Math.round(subtotal * 100.0) / 100.0);
    }

    public Long getIdDetalleVenta() {
        return idDetalleVenta;
    }

    public void setIdDetalleVenta(Long idDetalleVenta) {
        this.idDetalleVenta = idDetalleVenta;
    }

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof DetalleCompra))
            return false;

        DetalleCompra dc = (DetalleCompra) obj;
        return this.idProducto != null && this.idProducto.equals(dc.idProducto);
    }
}
