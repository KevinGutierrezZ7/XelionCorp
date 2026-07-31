package com.xelion.sistema.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PRODUCTOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_NB")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_MARCA_NB", nullable = true) // nullable = true permite que no tenga marca
    private Marca marca;

    @Column(name = "CODIGO_VC", nullable = false, unique = true)
    private String codigo;

    @Column(name = "NOMBRE_VC", nullable = false)
    private String nombre;

    @Column(name = "DESCRIPCION_VC", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "PRECIO_VENTA_DC", nullable = false)
    private java.math.BigDecimal precioVenta;

    @Column(name = "CANTIDAD_NB", nullable = false)
    private Integer cantidad;

    @Column(name = "STOCK_MINIMO_NB", nullable = false)
    private Integer stockMinimo;

    @Column(name = "IMAGEN_VC")
    private String imagen;

    @Column(name = "ACTIVO_BT")
    private Boolean activo;
}