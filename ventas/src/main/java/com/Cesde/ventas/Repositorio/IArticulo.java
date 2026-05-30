package com.Cesde.ventas.Repositorio;

import com.Cesde.ventas.Modelo.MArticulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IArticulo extends JpaRepository<MArticulo, Integer> {

    List<MArticulo> findByArticulo(String articulo);
}
