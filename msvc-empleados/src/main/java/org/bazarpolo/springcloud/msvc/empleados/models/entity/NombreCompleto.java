package org.bazarpolo.springcloud.msvc.empleados.models.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class NombreCompleto implements Serializable {
    private String apellido;
    private String nombre;

    public NombreCompleto(){}

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public NombreCompleto(
            @JsonProperty("nombre") String nombre,
            @JsonProperty("apellido") String apellido){
        this.apellido = apellido;
        this.nombre = nombre;
    }
    public NombreCompleto editarNombre(String nombre, String apellido){
        return new NombreCompleto(nombre,apellido);
    }

    public String getApellido() {
        return apellido;
    }

    public String getNombre() {
        return nombre;
    }
}
