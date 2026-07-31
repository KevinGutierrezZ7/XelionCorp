package com.xelion.sistema.service.impl;

import com.xelion.sistema.dto.ProductoRequestDTO;
import com.xelion.sistema.dto.ProductoResponseDTO;
import com.xelion.sistema.model.Producto;
import com.xelion.sistema.repository.ProductoRepository;
import com.xelion.sistema.service.ProductoService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public ProductoResponseDTO crearProducto(ProductoRequestDTO productoRequestDTO) {
        Producto producto = new Producto();
        producto.setIdMarca(productoRequestDTO.getIdMarca());
        producto.setCodigo(productoRequestDTO.getCodigo());
        producto.setNombre(productoRequestDTO.getNombre());
        producto.setDescripcion(productoRequestDTO.getDescripcion());
        producto.setPrecioVenta(productoRequestDTO.getPrecioVenta());
        producto.setCantidad(productoRequestDTO.getCantidad());
        producto.setStockMinimo(productoRequestDTO.getStockMinimo());
        producto.setImagen(productoRequestDTO.getImagen());
        producto.setActivo(productoRequestDTO.getActivo());

        Producto productoGuardado = productoRepository.save(producto);

        return new ProductoResponseDTO(
                productoGuardado.getId(),
                productoGuardado.getIdMarca(),
                productoGuardado.getCodigo(),
                productoGuardado.getNombre(),
                productoGuardado.getDescripcion(),
                productoGuardado.getPrecioVenta(),
                productoGuardado.getCantidad(),
                productoGuardado.getStockMinimo(),
                productoGuardado.getImagen(),
                productoGuardado.getActivo()
        );
    }

    @Override
    public List<ProductoResponseDTO> listarProductos() {
        List<Producto> productos = productoRepository.findAll();
        List<ProductoResponseDTO> productoResponseDTOs = new ArrayList<>();

        for (Producto producto : productos) {
            ProductoResponseDTO dto = new ProductoResponseDTO(
                    producto.getId(),
                    producto.getIdMarca(),
                    producto.getCodigo(),
                    producto.getNombre(),
                    producto.getDescripcion(),
                    producto.getPrecioVenta(),
                    producto.getCantidad(),
                    producto.getStockMinimo(),
                    producto.getImagen(),
                    producto.getActivo()
            );
            productoResponseDTOs.add(dto);
        }

        return productoResponseDTOs;
    }

    @Override
    public void eliminarProductoPorId(Long id) {
        productoRepository.deleteById(id);
    }
}
