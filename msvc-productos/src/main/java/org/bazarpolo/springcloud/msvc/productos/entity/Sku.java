package org.bazarpolo.springcloud.msvc.productos.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.util.Objects;

@Embeddable
public class Sku {
    // https://www.baeldung.com/jpa-persisting-enums-in-jpa
    @Enumerated(EnumType.STRING)
    private Categoria categoria;
    private String tipo;
    private String variante;
    private String tamanio;
    private String color;

    public Sku() {
    }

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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Sku sku = (Sku) o;
        return categoria == sku.categoria && Objects.equals(tipo, sku.tipo) && Objects.equals(variante, sku.variante) && Objects.equals(tamanio, sku.tamanio) && Objects.equals(color, sku.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(categoria, tipo, variante, tamanio, color);
    }
}
