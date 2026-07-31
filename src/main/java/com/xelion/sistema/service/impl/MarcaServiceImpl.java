package com.xelion.sistema.service.impl;

import com.xelion.sistema.dto.MarcaRequestDTO;
import com.xelion.sistema.dto.MarcaResponseDTO;
import com.xelion.sistema.model.Marca;
import com.xelion.sistema.repository.MarcaRepository;
import com.xelion.sistema.service.MarcaService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MarcaServiceImpl implements MarcaService {

    private final MarcaRepository marcaRepository;

    public MarcaServiceImpl(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    @Override
    public MarcaResponseDTO crearMarca(MarcaRequestDTO dto) {
        Marca marca = new Marca();
        marca.setNombre(dto.getNombre());

        Marca marcaGuardada = marcaRepository.save(marca);

        return new MarcaResponseDTO(marcaGuardada.getId(), marcaGuardada.getNombre());
    }

    @Override
    public List<MarcaResponseDTO> listarMarcas() {
        List<Marca> marcas = marcaRepository.findAll();
        List<MarcaResponseDTO> respuesta = new ArrayList<>();

        for (Marca marca : marcas) {
            respuesta.add(new MarcaResponseDTO(marca.getId(), marca.getNombre()));
        }

        return respuesta;
    }

    @Override
    public void eliminarMarcaPorId(Long id) {
        marcaRepository.deleteById(id);
    }
}
