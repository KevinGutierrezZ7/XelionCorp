package com.xelion.sistema.dto;

public class MarcaResponseDTO {
    private Long id;
    private String nombre;

    public MarcaResponseDTO() {
    }

    public MarcaResponseDTO(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
