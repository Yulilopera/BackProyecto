package com.Cesde.ventas.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "abonos")
public class MAbonos {

    // Atributos
    @Id
    @Column(name = "id_abonos", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    Integer idAbonos;

    @Column(nullable = false)
    Integer cliente;

    @Column(nullable = false)
    Integer factura;

    @Column(name = "valor_abonado", nullable = false)
    Double valorAbonado;

    @Column(name = "valor_restante", nullable = false)
    Double valorRestante;

    // Constructores
    public MAbonos(Integer idAbonos, Integer cliente, Integer factura, Double valorAbonado, Double valorRestante) {
        this.idAbonos = idAbonos;
        this.cliente = cliente;
        this.factura = factura;
        this.valorAbonado = valorAbonado;
        this.valorRestante = valorRestante;
    }

    public MAbonos() {
    }

    // Encapsulamiento
    public Integer getIdAbonos() {
        return idAbonos;
    }
    public void setIdAbonos(Integer idAbonos) {
        this.idAbonos = idAbonos;
    }

    public Integer getCliente() {
        return cliente;
    }
    public void setCliente(Integer cliente) {
        this.cliente = cliente;
    }

    public Integer getFactura() {
        return factura;
    }
    public void setFactura(Integer factura) {
        this.factura = factura;
    }

    public Double getValorAbonado() {
        return valorAbonado;
    }
    public void setValorAbonado(Double valorAbonado) {
        this.valorAbonado = valorAbonado;
    }

    public Double getValorRestante() {
        return valorRestante;
    }
    public void setValorRestante(Double valorRestante) {
        this.valorRestante = valorRestante;
    }
}
