package org.bazarpolo.springcloud.msvc.manualidades.models;

public class MaterialItemDTO {

    private Long materialId;

    private String nombre;

    private String categoria;

    private String descripcion;

    private double precio;

    private String unidad;

//    private double subtotal;

    private Integer cantidad;

    public Long getMaterialId() {
        return materialId;
    }

//    public double getSubtotal() {
//        return subtotal;
//    }
//
//    public void setSubtotal(double subtotal) {
//        this.subtotal = subtotal;
//    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public String getUnidad() {
        return unidad;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}
