package org.bazarpolo.springcloud.msvc_clientes.models.Entity;

import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class Direccion {
    // Atributos de Direccion - Value Object
    private String calle;
    private String numero;
    private String distrito;
    private String provincia;
    private String departamento;

    public Direccion() {
    }

    public String getCalle() {
        return calle;
    }

    public String getNumero() {
        return numero;
    }

    public String getDistrito() {
        return distrito;
    }

    public String getProvincia() {
        return provincia;
    }

    public String getDepartamento() {
        return departamento;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Direccion direccion = (Direccion) o;
        return Objects.equals(calle, direccion.calle) && Objects.equals(numero, direccion.numero) && Objects.equals(distrito, direccion.distrito) && Objects.equals(provincia, direccion.provincia) && Objects.equals(departamento, direccion.departamento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(calle, numero, distrito, provincia, departamento);
    }
}
