package com.Cesde.ventas.Repositorio;

import com.Cesde.ventas.Modelo.MDetalleFactura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IDetalleFactura extends JpaRepository<MDetalleFactura, Integer> {

    List<MDetalleFactura> findByFactura(Integer factura);
}
