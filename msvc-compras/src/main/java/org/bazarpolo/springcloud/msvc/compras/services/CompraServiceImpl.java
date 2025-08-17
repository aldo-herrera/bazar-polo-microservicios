package org.bazarpolo.springcloud.msvc.compras.services;

import feign.FeignException;
import org.bazarpolo.springcloud.msvc.compras.clients.ProductoClientRest;
import org.bazarpolo.springcloud.msvc.compras.clients.ProveedorClientRest;
import org.bazarpolo.springcloud.msvc.compras.models.CompraDTO;
import org.bazarpolo.springcloud.msvc.compras.models.EstadoProveedor;
import org.bazarpolo.springcloud.msvc.compras.models.Producto;
import org.bazarpolo.springcloud.msvc.compras.models.Proveedor;
import org.bazarpolo.springcloud.msvc.compras.models.entity.Compra;
import org.bazarpolo.springcloud.msvc.compras.models.entity.DetalleCompra;
import org.bazarpolo.springcloud.msvc.compras.models.entity.EstadoCompra;
import org.bazarpolo.springcloud.msvc.compras.repositories.CompraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class CompraServiceImpl implements CompraService {

    @Autowired
    private CompraRepository repository;

    @Autowired
    private ProductoClientRest productoClient;

    @Autowired
    private ProveedorClientRest proveedorClient;

    @Override
    @Transactional(readOnly = true)
    public List<Compra> listar() {
        return (List<Compra>) repository.findAll();
    }

    @Override
    public Optional<Compra> proveedor(Long id) {
        Optional<Compra> compra = repository.findById(id);
        if (compra.isPresent()) {
            try {
                Proveedor proveedor = proveedorClient.detalle(compra.get().getIdProveedor());
                compra.get().setProveedor(proveedor);
                return compra;
            } catch (FeignException e) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No hay proveedor");
            }
        }
        return compra;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Compra> porId(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    @Transactional
    @Override
    public Optional<Compra> crearCompra(CompraDTO dto) {
        Compra compra = new Compra();

        Proveedor proMsvc = proveedorClient.detalle(dto.getIdProveedor());

        if (proMsvc.getEstado() == EstadoProveedor.INACTIVO)
            return Optional.empty();

        compra.setIdProveedor(dto.getIdProveedor());
        compra.setEstadoCompra(dto.getEstadoCompra());
        compra.setFechaRecepcion(dto.getFechaRecepcion());
        compra.setFechaRegistro(dto.getFechaRegistro());

        for (DetalleCompra dc : dto.getDetalleCompras()) {
            Producto productoMsvc = productoClient.detalle(dc.getIdProducto());

            DetalleCompra detalle = new DetalleCompra();
            detalle.setIdProducto(dc.getIdProducto());
            detalle.setCantidad(dc.getCantidad());
            detalle.calcularSubtotal(productoMsvc.getPrecioCompra());

            compra.addDetalleCompra(detalle);

            if (dto.getEstadoCompra() == EstadoCompra.RECIBIDA)
                productoClient.actualizarStock(dc.getIdProducto(), detalle.getCantidad());
        }

        compra.calcularMontoTotal();
        return Optional.of(repository.save(compra));
    }

    @Override
    @Transactional
    public Optional<Compra> actualizarCompra(CompraDTO dto, Long id) {
        Optional<Compra> compraOptional = repository.findById(id);
        if (compraOptional.isEmpty())
            return Optional.empty();

        Compra compra = compraOptional.get();

        if (compra.getEstadoCompra() == EstadoCompra.RECIBIDA)
            return Optional.empty();

        if (compra.getEstadoCompra() == EstadoCompra.EN_PROCESO && dto.getEstadoCompra() == EstadoCompra.RECIBIDA) {
            for (DetalleCompra dc : compra.getDetalleCompras()) {
                productoClient.actualizarStock(dc.getIdProducto(), dc.getCantidad());
            }
        }

        Proveedor proMsvc = proveedorClient.detalle(dto.getIdProveedor());

        if (proMsvc.getEstado() == EstadoProveedor.INACTIVO)
            return Optional.empty();

        compra.setIdProveedor(dto.getIdProveedor());
        compra.setEstadoCompra(dto.getEstadoCompra());
        compra.setFechaRecepcion(dto.getFechaRecepcion());

        return Optional.of(repository.save(compra));
    }
}
