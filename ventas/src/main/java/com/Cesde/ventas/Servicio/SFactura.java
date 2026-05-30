package com.Cesde.ventas.Servicio;

import com.Cesde.ventas.Modelo.MFactura;
import com.Cesde.ventas.Repositorio.IFactura;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SFactura {

    @Autowired
    IFactura iFactura;

    public SFactura(IFactura iFactura) {
        this.iFactura = iFactura;
    }

    // Adicionar factura
    public MFactura adicionarRegistroFactura(MFactura mFactura) throws Exception {
        try {
            return iFactura.save(mFactura);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta general
    public List<MFactura> consultaGeneralFacturas() throws Exception {
        try {
            return iFactura.findAll();
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta individual por ID
    public MFactura consultaIndividualID(Integer idFactura) throws Exception {
        try {
            Optional<MFactura> registroEncontrado = iFactura.findById(idFactura);
            if (registroEncontrado.isPresent())
                return registroEncontrado.get();
            else
                throw new Exception("Factura no registrada");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta facturas por cliente
    public List<MFactura> consultaFacturasPorCliente(Integer idCliente) throws Exception {
        try {
            return iFactura.buscarFacturasPorCliente(idCliente);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Modificar factura
    public MFactura modificarFactura(Integer idFactura, MFactura mFactura) throws Exception {
        try {
            Optional<MFactura> registroEncontrado = iFactura.findById(idFactura);
            if (registroEncontrado.isPresent()) {
                MFactura nuevoRegistro = registroEncontrado.get();
                nuevoRegistro.setCliente(mFactura.getCliente());
                nuevoRegistro.setArticulo(mFactura.getArticulo());
                nuevoRegistro.setMetodoDePago(mFactura.getMetodoDePago());
                return iFactura.save(nuevoRegistro);
            } else
                throw new Exception("No se puede modificar porque la factura no está registrada");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Eliminar factura
    public Boolean eliminarFactura(Integer idFactura) throws Exception {
        try {
            Optional<MFactura> registroEncontrado = iFactura.findById(idFactura);
            if (registroEncontrado.isPresent()) {
                iFactura.deleteById(idFactura);
                return true;
            } else {
                throw new Exception("No se pudo eliminar porque la factura no está registrada");
            }
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }
}
