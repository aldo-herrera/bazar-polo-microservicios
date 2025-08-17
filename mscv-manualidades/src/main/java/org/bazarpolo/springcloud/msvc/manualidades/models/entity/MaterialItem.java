package org.bazarpolo.springcloud.msvc.manualidades.models.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "material_items", uniqueConstraints = @UniqueConstraint(columnNames = {"manualidad_id", "material_id"}))
public class MaterialItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "material_id")
    private Long materialId;
    private Integer cantidad;
    private double subtotal;

    public MaterialItem() {
    }

    public void calcularSubtotal(double precioCompra) {
        double total = precioCompra * cantidad;
        this.subtotal = Math.round(total * 100.0) / 100.0;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialItem)) {
            return false;
        }
        MaterialItem materialItem = (MaterialItem) obj;
        return this.materialId != null && this.materialId.equals(materialItem.getMaterialId());
    }

}
