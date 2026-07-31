package com.xelion.sistema.service;

import com.xelion.sistema.dto.ProductoRequestDTO;
import com.xelion.sistema.dto.ProductoResponseDTO;
import java.util.List;

public interface ProductoService {

    ProductoResponseDTO crearProducto(ProductoRequestDTO productoRequestDTO);

    List<ProductoResponseDTO> listarProductos();

    void eliminarProductoPorId(Long id);
}