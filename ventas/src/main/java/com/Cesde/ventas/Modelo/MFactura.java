package com.Cesde.ventas.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "factura")
public class MFactura {

    // Atributos
    @Id
    @Column(name = "id_factura", nullable = false)
    Integer idFactura;

    @Column(nullable = false)
    Integer cliente;

    @Column(nullable = false)
    Integer articulo;

    @Column(name = "metodo_de_pago", length = 50, nullable = false)
    String metodoDePago;

    // Constructores
    public MFactura(Integer idFactura, Integer cliente, Integer articulo, String metodoDePago) {
        this.idFactura = idFactura;
        this.cliente = cliente;
        this.articulo = articulo;
        this.metodoDePago = metodoDePago;
    }

    public MFactura() {
    }

    // Encapsulamiento
    public Integer getIdFactura() {
        return idFactura;
    }
    public void setIdFactura(Integer idFactura) {
        this.idFactura = idFactura;
    }

    public Integer getCliente() {
        return cliente;
    }
    public void setCliente(Integer cliente) {
        this.cliente = cliente;
    }

    public Integer getArticulo() {
        return articulo;
    }
    public void setArticulo(Integer articulo) {
        this.articulo = articulo;
    }

    public String getMetodoDePago() {
        return metodoDePago;
    }
    public void setMetodoDePago(String metodoDePago) {
        this.metodoDePago = metodoDePago;
    }
}
