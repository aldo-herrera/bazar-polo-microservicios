package org.bazarpolo.springcloud.msvc.compras.models;

public class Sku {
    private Categoria categoria;
    private String tipo;
    private String variante;
    private String tamanio;
    private String color;

    public Categoria getCategoria() {
        return categoria;
    }

    public String getTipo() {
        return tipo;
    }

    public String getVariante() {
        return variante;
    }

    public String getTamanio() {
        return tamanio;
    }

    public String getColor() {
        return color;
    }
}
