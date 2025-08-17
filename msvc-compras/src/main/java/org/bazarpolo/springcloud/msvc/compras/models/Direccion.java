package org.bazarpolo.springcloud.msvc.compras.models;

public class Direccion {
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
}
