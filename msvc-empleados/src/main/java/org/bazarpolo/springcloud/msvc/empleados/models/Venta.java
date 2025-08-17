package org.bazarpolo.springcloud.msvc.empleados.models;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Venta {
    private Long IdVenta;
    private String tipoVenta;
    private Long idEmpleado;
    //private Long idComprobante;
    private double monto;

    public Long getIdVenta() {
        return IdVenta;
    }

    public void setIdVenta(Long idVenta) {
        IdVenta = idVenta;
    }

    public String getTipoVenta() {
        return tipoVenta;
    }

    public void setTipoVenta(String tipoVenta) {
        this.tipoVenta = tipoVenta;
    }

    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}
