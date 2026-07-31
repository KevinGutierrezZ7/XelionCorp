package com.xelion.sistema.controller;

import com.xelion.sistema.dto.MarcaRequestDTO;
import com.xelion.sistema.dto.MarcaResponseDTO;
import com.xelion.sistema.service.MarcaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marcas")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @PostMapping
    public ResponseEntity<MarcaResponseDTO> crear(@RequestBody MarcaRequestDTO dto) {
        MarcaResponseDTO nuevaMarca = marcaService.crearMarca(dto);
        return new ResponseEntity<>(nuevaMarca, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<MarcaResponseDTO>> listar() {
        List<MarcaResponseDTO> lista = marcaService.listarMarcas();
        return ResponseEntity.ok(lista);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPorId(@PathVariable Long id) {
        marcaService.eliminarMarcaPorId(id);
        return ResponseEntity.noContent().build();
    }
}