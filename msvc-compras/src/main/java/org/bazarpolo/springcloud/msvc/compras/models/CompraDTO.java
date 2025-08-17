package org.bazarpolo.springcloud.msvc.compras.models;

import org.bazarpolo.springcloud.msvc.compras.models.entity.DetalleCompra;
import org.bazarpolo.springcloud.msvc.compras.models.entity.EstadoCompra;

import java.time.LocalDateTime;
import java.util.List;

public class CompraDTO {
    private Long idProveedor;
    private EstadoCompra estadoCompra;
    private LocalDateTime fechaRecepcion;
    private LocalDateTime fechaRegistro;
    private List<DetalleCompra> detalleCompras;

    public Long getIdProveedor() {
        return idProveedor;
    }

    public EstadoCompra getEstadoCompra() {
        return estadoCompra;
    }

    public LocalDateTime getFechaRecepcion() {
        return fechaRecepcion;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public List<DetalleCompra> getDetalleCompras() {
        return detalleCompras;
    }
}
