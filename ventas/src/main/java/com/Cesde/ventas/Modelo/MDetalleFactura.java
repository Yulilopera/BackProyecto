package com.Cesde.ventas.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "detalle_factura")
public class MDetalleFactura {

    // Atributos
    @Id
    @Column(name = "id_consecutivo", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    Integer idConsecutivo;

    @Column(nullable = false)
    Integer factura;

    @Column(nullable = false)
    Integer articulo;

    @Column(nullable = false)
    Integer cantidad;

    @Column(name = "valor_venta", nullable = false)
    Double valorVenta;

    // Constructores
    public MDetalleFactura(Integer idConsecutivo, Integer factura, Integer articulo, Integer cantidad, Double valorVenta) {
        this.idConsecutivo = idConsecutivo;
        this.factura = factura;
        this.articulo = articulo;
        this.cantidad = cantidad;
        this.valorVenta = valorVenta;
    }

    public MDetalleFactura() {
    }

    // Encapsulamiento
    public Integer getIdConsecutivo() {
        return idConsecutivo;
    }
    public void setIdConsecutivo(Integer idConsecutivo) {
        this.idConsecutivo = idConsecutivo;
    }

    public Integer getFactura() {
        return factura;
    }
    public void setFactura(Integer factura) {
        this.factura = factura;
    }

    public Integer getArticulo() {
        return articulo;
    }
    public void setArticulo(Integer articulo) {
        this.articulo = articulo;
    }

    public Integer getCantidad() {
        return cantidad;
    }
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getValorVenta() {
        return valorVenta;
    }
    public void setValorVenta(Double valorVenta) {
        this.valorVenta = valorVenta;
    }
}
