package org.bazarpolo.springcloud.msvc_clientes.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.List;

//POJO
public class Venta {
    private Long idVenta;
    private Long idEmpleado;
    private Long idCliente;
    private double monto;
    private double montoAdelantado;
    private String tipoVenta;
    private String estado;

    @JsonProperty("fecha")
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime fecha;
    private List<Long> idDetalles;
    private List<Long> idManualidadesDetalles;
    private List<Long> idManualidades;

    public Long getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(Long idVenta) {
        this.idVenta = idVenta;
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

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public double getMontoAdelantado() {
        return montoAdelantado;
    }

    public void setMontoAdelantado(double montoAdelantado) {
        this.montoAdelantado = montoAdelantado;
    }

    public String getTipoVenta() {
        return tipoVenta;
    }

    public void setTipoVenta(String tipoVenta) {
        this.tipoVenta = tipoVenta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public List<Long> getIdDetalles() {
        return idDetalles;
    }

    public void setIdDetalles(List<Long> idDetalles) {
        this.idDetalles = idDetalles;
    }

    public List<Long> getIdManualidadesDetalles() {
        return idManualidadesDetalles;
    }

    public void setIdManualidadesDetalles(List<Long> idManualidadesDetalles) {
        this.idManualidadesDetalles = idManualidadesDetalles;
    }

    public List<Long> getIdManualidades() {
        return idManualidades;
    }

    public void setIdManualidades(List<Long> idManualidades) {
        this.idManualidades = idManualidades;
    }
}
