package com.Cesde.ventas.Servicio;

import com.Cesde.ventas.Modelo.MAbonos;
import com.Cesde.ventas.Repositorio.IAbonos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SAbonos {

    @Autowired
    IAbonos iAbonos;

    public SAbonos(IAbonos iAbonos) {
        this.iAbonos = iAbonos;
    }

    // Adicionar abono
    public MAbonos adicionarRegistroAbono(MAbonos mAbonos) throws Exception {
        try {
            return iAbonos.save(mAbonos);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta general
    public List<MAbonos> consultaGeneralAbonos() throws Exception {
        try {
            return iAbonos.findAll();
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta individual por ID
    public MAbonos consultaIndividualID(Integer idAbonos) throws Exception {
        try {
            Optional<MAbonos> registroEncontrado = iAbonos.findById(idAbonos);
            if (registroEncontrado.isPresent())
                return registroEncontrado.get();
            else
                throw new Exception("Abono no registrado");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta abonos por cliente
    public List<MAbonos> consultaPorCliente(Integer cliente) throws Exception {
        try {
            return iAbonos.findByCliente(cliente);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta abonos por factura
    public List<MAbonos> consultaPorFactura(Integer factura) throws Exception {
        try {
            return iAbonos.findByFactura(factura);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Modificar abono
    public MAbonos modificarAbono(Integer idAbonos, MAbonos mAbonos) throws Exception {
        try {
            Optional<MAbonos> registroEncontrado = iAbonos.findById(idAbonos);
            if (registroEncontrado.isPresent()) {
                MAbonos nuevoRegistro = registroEncontrado.get();
                nuevoRegistro.setCliente(mAbonos.getCliente());
                nuevoRegistro.setFactura(mAbonos.getFactura());
                nuevoRegistro.setValorAbonado(mAbonos.getValorAbonado());
                nuevoRegistro.setValorRestante(mAbonos.getValorRestante());
                return iAbonos.save(nuevoRegistro);
            } else
                throw new Exception("No se puede modificar porque el abono no está registrado");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Eliminar abono
    public Boolean eliminarAbono(Integer idAbonos) throws Exception {
        try {
            Optional<MAbonos> registroEncontrado = iAbonos.findById(idAbonos);
            if (registroEncontrado.isPresent()) {
                iAbonos.deleteById(idAbonos);
                return true;
            } else {
                throw new Exception("No se pudo eliminar porque el abono no está registrado");
            }
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }
}
