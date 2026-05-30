package com.Cesde.ventas.Servicio;

import com.Cesde.ventas.Modelo.MDetalleFactura;
import com.Cesde.ventas.Repositorio.IDetalleFactura;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SDetalleFactura {

    @Autowired
    IDetalleFactura iDetalleFactura;

    public SDetalleFactura(IDetalleFactura iDetalleFactura) {
        this.iDetalleFactura = iDetalleFactura;
    }

    // Adicionar detalle factura
    public MDetalleFactura adicionarRegistroDetalleFactura(MDetalleFactura mDetalleFactura) throws Exception {
        try {
            return iDetalleFactura.save(mDetalleFactura);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta general
    public List<MDetalleFactura> consultaGeneralDetalleFactura() throws Exception {
        try {
            return iDetalleFactura.findAll();
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta individual por ID
    public MDetalleFactura consultaIndividualID(Integer idConsecutivo) throws Exception {
        try {
            Optional<MDetalleFactura> registroEncontrado = iDetalleFactura.findById(idConsecutivo);
            if (registroEncontrado.isPresent())
                return registroEncontrado.get();
            else
                throw new Exception("Detalle de factura no registrado");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta por factura
    public List<MDetalleFactura> consultaPorFactura(Integer factura) throws Exception {
        try {
            return iDetalleFactura.findByFactura(factura);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Modificar detalle factura
    public MDetalleFactura modificarDetalleFactura(Integer idConsecutivo, MDetalleFactura mDetalleFactura) throws Exception {
        try {
            Optional<MDetalleFactura> registroEncontrado = iDetalleFactura.findById(idConsecutivo);
            if (registroEncontrado.isPresent()) {
                MDetalleFactura nuevoRegistro = registroEncontrado.get();
                nuevoRegistro.setFactura(mDetalleFactura.getFactura());
                nuevoRegistro.setArticulo(mDetalleFactura.getArticulo());
                nuevoRegistro.setCantidad(mDetalleFactura.getCantidad());
                nuevoRegistro.setValorVenta(mDetalleFactura.getValorVenta());
                return iDetalleFactura.save(nuevoRegistro);
            } else
                throw new Exception("No se puede modificar porque el detalle no está registrado");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Eliminar detalle factura
    public Boolean eliminarDetalleFactura(Integer idConsecutivo) throws Exception {
        try {
            Optional<MDetalleFactura> registroEncontrado = iDetalleFactura.findById(idConsecutivo);
            if (registroEncontrado.isPresent()) {
                iDetalleFactura.deleteById(idConsecutivo);
                return true;
            } else {
                throw new Exception("No se pudo eliminar porque el detalle no está registrado");
            }
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }
}
