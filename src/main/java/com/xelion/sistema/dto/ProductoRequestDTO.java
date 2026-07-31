package com.xelion.sistema.dto;
import java.math.BigDecimal;
public class ProductoRequestDTO {

    private Long idMarca;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal precioVenta;
    private Integer cantidad;
    private Integer stockMinimo;
    private String imagen;
    private Boolean activo;

    public ProductoRequestDTO() {
    }

    public ProductoRequestDTO(Long idMarca, String codigo, String nombre, String descripcion, BigDecimal precioVenta, Integer cantidad, Integer stockMinimo, String imagen, Boolean activo) {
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
