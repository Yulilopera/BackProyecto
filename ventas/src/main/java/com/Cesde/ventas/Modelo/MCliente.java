package com.Cesde.ventas.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "clientes")
public class MCliente {

    // Atributos
    @Id
    @Column(name = "id_cliente", nullable = false)
    Integer idCliente;

    @Column(length = 100, nullable = false)
    String cliente;

    @Column(length = 15, nullable = false)
    String telefono;

    @Column(nullable = false)
    Double deuda;

    // Constructores
    public MCliente(Integer idCliente, String cliente, String telefono, Double deuda) {
        this.idCliente = idCliente;
        this.cliente = cliente;
        this.telefono = telefono;
        this.deuda = deuda;
    }

    public MCliente() {
    }

    // Encapsulamiento
    public Integer getIdCliente() {
        return idCliente;
    }
    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public String getCliente() {
        return cliente;
    }
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Double getDeuda() {
        return deuda;
    }
    public void setDeuda(Double deuda) {
        this.deuda = deuda;
    }
}
