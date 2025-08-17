package org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
//Pojo

public class Empleado {
    private Long IdEmpleado;
    private String rol;
    @Embedded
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

    public NombreCompleto getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(NombreCompleto nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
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
}
