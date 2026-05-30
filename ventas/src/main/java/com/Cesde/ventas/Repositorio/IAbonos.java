package com.Cesde.ventas.Repositorio;

import com.Cesde.ventas.Modelo.MAbonos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IAbonos extends JpaRepository<MAbonos, Integer> {

    List<MAbonos> findByCliente(Integer cliente);
    List<MAbonos> findByFactura(Integer factura);
}
