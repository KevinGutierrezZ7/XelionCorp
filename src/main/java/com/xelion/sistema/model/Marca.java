package com.xelion.sistema.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "marcas")
@Data // Genera Getters, Setters, toString, equals y hashCode automáticamente
@NoArgsConstructor // Genera constructor vacío (obligatorio para JPA)
@AllArgsConstructor // Genera constructor con todos los atributos

public class Marca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_NB")
    private Long id;

    @Column(name = "NOMBRE_VC", nullable = false)
    private String nombre;
}
