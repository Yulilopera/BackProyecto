package com.Cesde.ventas.Repositorio;

import com.Cesde.ventas.Modelo.MCliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICliente extends JpaRepository<MCliente, Integer> {

    List<MCliente> findByCliente(String cliente);
}
