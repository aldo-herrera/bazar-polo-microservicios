package org.bazarpolo.springcloud.mscv.ventas.models.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "manualidad_detalle")
public class ManualidadDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "manualidad_id")
    private Long manualidadId;

    private int cantidad;
    private double subtotal;

    @ManyToOne
    @JoinColumn(name = "venta_id")
    private Venta venta;


    public void calcularSubtotal(double precioManualidad) {
        double total = cantidad * precioManualidad;
        setSubtotal(Math.round(total * 100.0) / 100.0);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getmanualidadId() {
        return manualidadId;
    }

    public void setmanualidadId(Long idmanualidad) {
        manualidadId = idmanualidad;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManualidadDetalle)) {
            return false;
        }
        ManualidadDetalle manualidadDetalle = (ManualidadDetalle) obj;
        return this.manualidadId!= null && this.manualidadId.equals(manualidadDetalle.manualidadId);
    }


}
