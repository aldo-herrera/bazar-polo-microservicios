package org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Entity;

import jakarta.persistence.*;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Empleado;
import org.bazarpolo.springcloud.mscv.orden_fabricacion.mscv_orden_fabricacion.models.Manualidad;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orden_fabricaciones")
public class OrdenFabricacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_orden")
    private EstadoOrden estado;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "orden_fabricacion_id")
    private List<DetalleOrdenFabricacion> listaDetalles;

    private LocalDateTime fechaOrden;

    private LocalDateTime fechaEntrega;

    @Column(name = "id_empleado")
    private Long idEmpleado;

    @Transient
    private List<Manualidad> manualidades;

    public void addDetalleOrden(DetalleOrdenFabricacion detalle) {
        listaDetalles.add(detalle);
    }

    public void putDetalleOrden(DetalleOrdenFabricacion detalle) {
        for (int i = 0; i < listaDetalles.size(); i++) {
            DetalleOrdenFabricacion d = listaDetalles.get(i);
            if (d.equals(detalle)) {
                d.setCantidad(detalle.getCantidad());
                listaDetalles.set(i, d);
                return;
            }
        }
        listaDetalles.add(detalle);
    }

    public void removeDetalleOrden(Long manualidadId) {
        listaDetalles.removeIf(d -> d.getIdManualidad().equals(manualidadId));
    }

    public void removeDetalleOrdenPorDetalleId(Long detalleId) {
        listaDetalles.removeIf(d -> d.getId().equals(detalleId));
    }

    public boolean cambiarEstado(EstadoOrden nuevoEstado) {
        if (this.estado == EstadoOrden.CANCELADA)
            return false;
        if (this.estado == EstadoOrden.COMPLETADA)
            return nuevoEstado == EstadoOrden.EN_PROCESO;
        return true;
    }


    public EstadoOrden getEstado() {
        return estado;
    }

    public void setEstado(EstadoOrden estado) {
        this.estado = estado;
    }

    public List<Manualidad> getManualidades() {
        return manualidades;
    }

    public void setManualidades(List<Manualidad> manualidades) {
        this.manualidades = manualidades;
    }
    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public OrdenFabricacion(){
        listaDetalles = new ArrayList<>();
    }

    public List<DetalleOrdenFabricacion> getListaDetalles() {
        return listaDetalles;
    }

    public void setListaDetalles(List<DetalleOrdenFabricacion> listaDetalles) {
        this.listaDetalles = listaDetalles;
    }

    public LocalDateTime getFechaOrden() {
        return fechaOrden;
    }

    public void setFechaOrden(LocalDateTime fechaOrden) {
        this.fechaOrden = fechaOrden;
    }

    public LocalDateTime getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDateTime fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
