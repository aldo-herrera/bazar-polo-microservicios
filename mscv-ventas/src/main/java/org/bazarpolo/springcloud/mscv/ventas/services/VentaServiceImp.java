package org.bazarpolo.springcloud.mscv.ventas.services;

import feign.FeignException;
import org.bazarpolo.springcloud.mscv.ventas.client.ClienteClientRest;
import org.bazarpolo.springcloud.mscv.ventas.client.EmpleadoClientRest;
import org.bazarpolo.springcloud.mscv.ventas.client.ManualidadClientRest;
import org.bazarpolo.springcloud.mscv.ventas.client.ProductoClientRest;
import org.bazarpolo.springcloud.mscv.ventas.models.*;
import org.bazarpolo.springcloud.mscv.ventas.models.entity.ManualidadDetalle;
import org.bazarpolo.springcloud.mscv.ventas.models.entity.ProductoDetalle;
import org.bazarpolo.springcloud.mscv.ventas.models.entity.TipoVenta;
import org.bazarpolo.springcloud.mscv.ventas.models.entity.Venta;
import org.bazarpolo.springcloud.mscv.ventas.models.Empleado;
import org.bazarpolo.springcloud.mscv.ventas.models.Manualidad;
import org.bazarpolo.springcloud.mscv.ventas.models.Producto;
import org.bazarpolo.springcloud.mscv.ventas.models.dtos.ManualidadVentaDTO;
import org.bazarpolo.springcloud.mscv.ventas.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
@Service
public class VentaServiceImp implements VentaService {
    @Autowired
    private VentaRepository repository;
    @Autowired
    private EmpleadoClientRest clientRest;

    @Autowired
    private ManualidadClientRest manualidadClientRest;
    @Autowired
    private ClienteClientRest clienteClientRest;
    @Autowired
    private ProductoClientRest clientProducto;

    @Override
    public List<Venta> listar() {
        return (List<Venta>) repository.findAll();
    }

    @Override
    public Optional<Venta> porId(Long id) {
        return repository.findById(id);
    }


    @Override
    public Venta guardar(Venta venta) {
        try {
            clientRest.detalle(venta.getIdEmpleado());
        } catch (FeignException.NotFound fe) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Empleado no existe"
            );
        }
        try {
            clienteClientRest.detalle(venta.getIdCliente());
        } catch (FeignException.NotFound fe) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Cliente no existe"
            );
        }

        return repository.save(venta);
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);

    }

    @Override
    public Optional<Venta> cliente(Long id) {
        Optional<Venta> venta = repository.findById(id);
        if (venta.isPresent()) {
            try {
                Cliente cliente = clienteClientRest.detalle(venta.get().getIdCliente());
                venta.get().setCliente(cliente);
            } catch (FeignException e) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No hay cliente");
            }
        }
        return venta;
    }

    // Helper method to initialize Venta object
    private Venta inicializarVenta(Venta venta, TipoVenta tipoVenta) {
        Venta nuevaVenta = new Venta();
        nuevaVenta.setIdEmpleado(venta.getIdEmpleado());
        nuevaVenta.setTipoVenta(tipoVenta);
        nuevaVenta.setMontoAdelantado(venta.getMontoAdelantado());
        nuevaVenta.setIdCliente(venta.getIdCliente());
        return nuevaVenta;
    }

    @Override
    public Venta ventaProducto(Venta venta) {
        Venta venta1 = new Venta();
        venta1.setIdEmpleado(venta.getIdEmpleado());
        venta1.setTipoVenta(venta.getTipoVenta());
        venta1.setMontoAdelantado(venta.getMontoAdelantado());
        venta1.setEstadoVenta(venta.getEstadoVenta());
        venta1.setIdCliente(venta.getIdCliente());
        try {
            for (ProductoDetalle pd : venta.getDetalles()) {
                Producto producto = clientProducto.detalle(pd.getIdProducto());

                ProductoDetalle detalle = new ProductoDetalle();
                detalle.setIdProducto(pd.getIdProducto());
                if (!venta.getTipoVenta().equals(TipoVenta.PEDIDO)) {
                    if (producto.getStock() < detalle.getCantidad()) {
                        venta1.setTipoVenta(TipoVenta.PEDIDO);
                    }
                    producto.setStock(producto.getStock() - pd.getCantidad());
                }
                detalle.setCantidad(pd.getCantidad());
                detalle.calcularSubtotal(producto.getPrecioVenta());
                clientProducto.editar(producto, producto.getId());
                venta1.addProductoDetalle(detalle);
            }

            venta1.calcularMontoTotal();
            return guardar(venta1);
        } catch (FeignException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No hay detalles");
        }
    }


    @Override
    public Optional<Venta> empleado(Long id) {
        Optional<Venta> venta = repository.findById(id);
        if (venta.isPresent()) {
            try {
                Empleado empleado = clientRest.detalle(venta.get().getIdEmpleado());
                venta.get().setEmpleado(empleado);
                return venta;
            } catch (FeignException e) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No hay empleado");
            }
        }
        return venta;
    }

    @Override
    public Optional<Venta> registrarVentaManualidad(ManualidadVentaDTO dto) {
        Venta venta = new Venta();
        venta.setIdEmpleado(dto.getIdEmpleado());
        venta.setTipoVenta(dto.getTipoVenta());
        venta.setMontoAdelantado(dto.getMontoAdelantado());
        venta.setIdCliente(dto.getIdCliente());
        venta.setEstadoVenta(dto.getEstadoVenta());

        for (ManualidadDetalle mdDto : dto.getManualidadDetalles()) {
            Manualidad manualidad = manualidadClientRest.detalle(mdDto.getmanualidadId());

            ManualidadDetalle detalle = new ManualidadDetalle();
            detalle.setmanualidadId(mdDto.getmanualidadId());
            detalle.setCantidad(mdDto.getCantidad());
            detalle.calcularSubtotal(manualidad.getPrecioManualidad());

            venta.addManualidadDetalle(detalle);
        }
        venta.calcularMontoTotal();
        return Optional.of(guardar(venta));
    }

}
