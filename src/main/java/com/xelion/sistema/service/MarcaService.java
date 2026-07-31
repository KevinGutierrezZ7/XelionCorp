package com.xelion.sistema.service;

import com.xelion.sistema.dto.MarcaRequestDTO;
import com.xelion.sistema.dto.MarcaResponseDTO;

import java.util.List;

public interface MarcaService {
    MarcaResponseDTO crearMarca(MarcaRequestDTO dto);
    List<MarcaResponseDTO> listarMarcas();
    void eliminarMarcaPorId(Long id);
}
