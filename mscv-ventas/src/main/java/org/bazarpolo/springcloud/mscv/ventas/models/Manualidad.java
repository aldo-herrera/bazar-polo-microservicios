package org.bazarpolo.springcloud.mscv.ventas.models;

public class Manualidad {
    private Long id;
    private String nombre;
    private String descripcion;
    private double precioManualidad;

    public double getPrecioManualidad() {
        return precioManualidad;
    }

    public void setPrecioManualidad(double precioManualidad) {
        this.precioManualidad = precioManualidad;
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
}
