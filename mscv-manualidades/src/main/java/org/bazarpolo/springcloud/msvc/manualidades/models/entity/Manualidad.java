package org.bazarpolo.springcloud.msvc.manualidades.models.entity;

import jakarta.persistence.*;
import org.bazarpolo.springcloud.msvc.manualidades.models.Material;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "manualidades")
public class Manualidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String nombre;
    private String descripcion;
    private double precioManualidad;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "manualidad_id")
    private List<MaterialItem> materialItems;

    @Transient
    private List<Material> materiales;

    public Manualidad() {
        materialItems = new ArrayList<>();
        materiales = new ArrayList<>();
    }

    public Manualidad(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecioManualidad() {
        return precioManualidad;
    }

    public void setPrecioManualidad(double precioManualidad) {
        this.precioManualidad = precioManualidad;
    }

    public List<MaterialItem> getMaterialItems() {
        return materialItems;
    }

    public void setMaterialItems(List<MaterialItem> materialItems) {
        this.materialItems = materialItems;
    }

    public void calcularMontoTotal() {
        double montoTotal = 0;
        for (MaterialItem mi : materialItems) {
            montoTotal += mi.getSubtotal();
        }
        this.precioManualidad = montoTotal;
    }

    public void addMaterialItem(MaterialItem materialItem) {
        materialItems.add(materialItem);
    }

    public void removeMaterialItem(MaterialItem materialItem) {
        materialItems.removeIf(mi -> mi.getMaterialId().equals(materialItem.getMaterialId()));
    }

    public List<Material> getMateriales() {
        return materiales;
    }

    public void setMateriales(List<Material> materiales) {
        this.materiales = materiales;
    }
}
