package org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Entity;

import jakarta.persistence.*;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Manualidad;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "detalle_ordenes")
public class DetalleOrdenFabricacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long manualidadId;
    private int cantidad;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdManualidad() {
        return manualidadId;
    }

    public void setIdManualidad(Long idManualidad) {
        this.manualidadId = idManualidad;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

}
