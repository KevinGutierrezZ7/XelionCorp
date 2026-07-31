package com.xelion.sistema.service.impl;

import com.xelion.sistema.dto.ProductoRequestDTO;
import com.xelion.sistema.dto.ProductoResponseDTO;
import com.xelion.sistema.model.Marca;
import com.xelion.sistema.model.Producto;
import com.xelion.sistema.repository.MarcaRepository;
import com.xelion.sistema.repository.ProductoRepository;
import com.xelion.sistema.service.ProductoService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final MarcaRepository marcaRepository; 

    public ProductoServiceImpl(ProductoRepository productoRepository, MarcaRepository marcaRepository) {
        this.productoRepository = productoRepository;
        this.marcaRepository = marcaRepository;
    }

    @Override
    public ProductoResponseDTO crearProducto(ProductoRequestDTO productoRequestDTO) {
        Producto producto = new Producto();
        if (productoRequestDTO.getIdMarca() != null) {
        Marca marca = marcaRepository.findById(productoRequestDTO.getIdMarca())
            .orElseThrow(() -> new RuntimeException("Marca no encontrada"));
        producto.setMarca(marca);
    }
        producto.setCodigo(productoRequestDTO.getCodigo());
        producto.setNombre(productoRequestDTO.getNombre());
        producto.setDescripcion(productoRequestDTO.getDescripcion());
        producto.setPrecioVenta(productoRequestDTO.getPrecioVenta());
        producto.setCantidad(productoRequestDTO.getCantidad());
        producto.setStockMinimo(productoRequestDTO.getStockMinimo());
        producto.setImagen(productoRequestDTO.getImagen());
        producto.setActivo(productoRequestDTO.getActivo());

        Producto productoGuardado = productoRepository.save(producto);

        Long idMarcaGuardada = productoGuardado.getMarca() != null ? productoGuardado.getMarca().getId() : null;

        return new ProductoResponseDTO(
                productoGuardado.getId(),
                idMarcaGuardada,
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
            Long idMarca = producto.getMarca() != null ? producto.getMarca().getId() : null;
            ProductoResponseDTO dto = new ProductoResponseDTO(
                    producto.getId(),
                    idMarca,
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
