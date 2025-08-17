package org.bazarpolo.springcloud.mscv.ventas.models.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "producto_detalle")
public class ProductoDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private Long IdProducto;
    private int cantidad;
    private double subtotal;
    public void calcularSubtotal(double precioVenta) {
        double subtotal = cantidad * precioVenta;
        setSubtotal(Math.round(subtotal * 100.0) / 100.0);
    }
    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public Long getIdProducto() {
        return IdProducto;
    }

    public void setIdProducto(Long idProducto) {
        IdProducto = idProducto;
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
}
