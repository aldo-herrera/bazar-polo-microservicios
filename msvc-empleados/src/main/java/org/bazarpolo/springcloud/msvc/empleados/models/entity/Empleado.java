package org.bazarpolo.springcloud.msvc.empleados.models.entity;

import jakarta.persistence.*;
import org.bazarpolo.springcloud.msvc.empleados.models.Comprobante;
import org.bazarpolo.springcloud.msvc.empleados.models.Venta;

import java.util.List;

@Entity
@Table(name="empleados")

public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long IdEmpleado;
    private String rol;
    @Embedded
    private NombreCompleto nombreCompleto;
    @Column(unique = true)
    private String dni;
    private String password;
    @Column(unique = true)
    private int telefono;
    @Transient
    private List<Comprobante> comprobantes;

    public List<Venta> getVentas() {
        return ventas;
    }

    public void setVentas(List<Venta> ventas) {
        this.ventas = ventas;
    }

    @Transient
    private List<Venta> ventas;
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

    public List<Comprobante> getComprobantes() {
        return comprobantes;
    }

    public void setComprobantes(List<Comprobante> comprobantes) {
        this.comprobantes = comprobantes;
    }
}
