package org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models;

import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class NombreCompleto implements Serializable {
    private String apellido;
    private String nombre;

    public NombreCompleto(String nombre, String apellido){
        this.apellido = apellido;
        this.nombre = nombre;
    }
    public NombreCompleto editarNombre(String nombre, String apellido){
        return new NombreCompleto(nombre,apellido);
    }
}
