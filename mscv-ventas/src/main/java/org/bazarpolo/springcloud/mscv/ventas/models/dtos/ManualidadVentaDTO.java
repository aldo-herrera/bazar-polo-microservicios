package org.bazarpolo.springcloud.mscv.ventas.models.dtos;

import org.bazarpolo.springcloud.mscv.ventas.models.entity.Estado;
import org.bazarpolo.springcloud.mscv.ventas.models.entity.ManualidadDetalle;
import org.bazarpolo.springcloud.mscv.ventas.models.entity.TipoVenta;

import java.util.List;

public class ManualidadVentaDTO {
    private Long idEmpleado;
    private Long idCliente;
    private double montoAdelantado;
    private TipoVenta tipoVenta;
    private List<ManualidadDetalle> manualidadDetalles;
    private Estado estadoVenta;

    public Estado getEstadoVenta() {
        return estadoVenta;
    }

    public void setEstadoVenta(Estado estadoVenta) {
        this.estadoVenta = estadoVenta;
    }

    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public double getMontoAdelantado() {
        return montoAdelantado;
    }

    public void setMontoAdelantado(double montoAdelantado) {
        this.montoAdelantado = montoAdelantado;
    }

    public TipoVenta getTipoVenta() {
        return tipoVenta;
    }

    public void setTipoVenta(TipoVenta tipoVenta) {
        this.tipoVenta = tipoVenta;
    }

    public List<ManualidadDetalle> getManualidadDetalles() {
        return manualidadDetalles;
    }

    public void setManualidadDetalles(List<ManualidadDetalle> manualidadDetalles) {
        this.manualidadDetalles = manualidadDetalles;
    }

}
