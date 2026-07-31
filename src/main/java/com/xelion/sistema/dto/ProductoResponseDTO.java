package com.xelion.sistema.dto;

import java.math.BigDecimal;

public class ProductoResponseDTO {

    private Long id;
    private Long idMarca;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal precioVenta;
    private Integer cantidad;
    private Integer stockMinimo;
    private String imagen;
    private Boolean activo;

    public ProductoResponseDTO() {
    }

    public ProductoResponseDTO(Long id, Long idMarca, String codigo, String nombre, String descripcion, BigDecimal precioVenta, Integer cantidad, Integer stockMinimo, String imagen, Boolean activo) {
        this.id = id;
        this.idMarca = idMarca;
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioVenta = precioVenta;
        this.cantidad = cantidad;
        this.stockMinimo = stockMinimo;
        this.imagen = imagen;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(Long idMarca) {
        this.idMarca = idMarca;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(BigDecimal precioVenta) {
        this.precioVenta = precioVenta;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Integer getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(Integer stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}
