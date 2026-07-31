package com.xelion.sistema.dto;

public class MarcaRequestDTO {

    private String nombre;

    public MarcaRequestDTO() {
    }

    public MarcaRequestDTO(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}