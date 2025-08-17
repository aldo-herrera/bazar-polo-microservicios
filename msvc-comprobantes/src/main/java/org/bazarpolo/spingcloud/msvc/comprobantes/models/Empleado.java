package org.bazarpolo.spingcloud.msvc.comprobantes.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

public class Empleado {
    private Long IdEmpleado;
    private String rol;
    private NombreCompleto nombreCompleto;
    private String dni;
    private String password;
    private int telefono;

    public Long getIdEmpleado() {
        return IdEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        IdEmpleado = idEmpleado;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }


    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public NombreCompleto getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(NombreCompleto nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
}
