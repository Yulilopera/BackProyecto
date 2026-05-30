package com.Cesde.ventas.Repositorio;

import com.Cesde.ventas.Modelo.MFactura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IFactura extends JpaRepository<MFactura, Integer> {

    List<MFactura> findByCliente(Integer cliente);

    @Query(value = "SELECT F.id_factura, F.cliente, C.cliente AS nombre_cliente, " +
            "F.articulo, F.metodo_de_pago FROM factura F " +
            "INNER JOIN clientes C ON F.cliente = C.id_cliente " +
            "WHERE F.cliente = :idCliente", nativeQuery = true)
    List<MFactura> buscarFacturasPorCliente(@Param("idCliente") Integer idCliente);
}
