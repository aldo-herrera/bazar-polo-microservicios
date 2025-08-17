package org.bazarpolo.springcloud.msvc.compras.models;

public class Proveedor {
    private long idProveedor;
    private String nombre;
    private String ruc;
    private String telefono;
    private String correo;
    private EstadoProveedor estado;
    private Direccion direccion;

    public long getIdProveedor() {
        return idProveedor;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRuc() {
        return ruc;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public EstadoProveedor getEstado() {
        return estado;
    }

    public Direccion getDireccion() {
        return direccion;
    }
}
