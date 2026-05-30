package com.Cesde.ventas.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "articulo")
public class MArticulo {

    // Atributos
    @Id
    @Column(name = "id_articulo", nullable = false)
    Integer idArticulo;

    @Column(length = 100, nullable = false)
    String articulo;

    @Column(name = "valor_neto", nullable = false)
    Double valorNeto;

    @Column(name = "valor_cobrado", nullable = false)
    Double valorCobrado;

    @Column(nullable = false)
    Double ganacia;

    // Constructores
    public MArticulo(Integer idArticulo, String articulo, Double valorNeto, Double valorCobrado, Double ganacia) {
        this.idArticulo = idArticulo;
        this.articulo = articulo;
        this.valorNeto = valorNeto;
        this.valorCobrado = valorCobrado;
        this.ganacia = ganacia;
    }

    public MArticulo() {
    }

    // Encapsulamiento
    public Integer getIdArticulo() {
        return idArticulo;
    }
    public void setIdArticulo(Integer idArticulo) {
        this.idArticulo = idArticulo;
    }

    public String getArticulo() {
        return articulo;
    }
    public void setArticulo(String articulo) {
        this.articulo = articulo;
    }

    public Double getValorNeto() {
        return valorNeto;
    }
    public void setValorNeto(Double valorNeto) {
        this.valorNeto = valorNeto;
    }

    public Double getValorCobrado() {
        return valorCobrado;
    }
    public void setValorCobrado(Double valorCobrado) {
        this.valorCobrado = valorCobrado;
    }

    public Double getGanacia() {
        return ganacia;
    }
    public void setGanacia(Double ganacia) {
        this.ganacia = ganacia;
    }
}
