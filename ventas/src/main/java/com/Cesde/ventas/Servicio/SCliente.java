package com.Cesde.ventas.Servicio;

import com.Cesde.ventas.Modelo.MCliente;
import com.Cesde.ventas.Repositorio.ICliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SCliente {

    @Autowired
    ICliente iCliente;

    public SCliente(ICliente iCliente) {
        this.iCliente = iCliente;
    }

    // Adicionar un registro cliente
    public MCliente adicionarRegistroCliente(MCliente mCliente) throws Exception {
        try {
            return iCliente.save(mCliente);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta de todos los registros del cliente
    public List<MCliente> consultaGeneralClientes() throws Exception {
        try {
            return iCliente.findAll();
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta individual por ID
    public MCliente consultaIndividualID(Integer idCliente) throws Exception {
        try {
            Optional<MCliente> registroEncontrado = iCliente.findById(idCliente);
            if (registroEncontrado.isPresent())
                return registroEncontrado.get();
            else
                throw new Exception("Cliente no registrado");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta individual por nombre
    public List<MCliente> consultaIndividualNombre(String cliente) throws Exception {
        try {
            return iCliente.findByCliente(cliente);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Modificar un registro cliente
    public MCliente modificarCliente(Integer idCliente, MCliente mCliente) throws Exception {
        try {
            Optional<MCliente> registroEncontrado = iCliente.findById(idCliente);
            if (registroEncontrado.isPresent()) {
                MCliente nuevoRegistro = registroEncontrado.get();
                nuevoRegistro.setCliente(mCliente.getCliente());
                nuevoRegistro.setTelefono(mCliente.getTelefono());
                nuevoRegistro.setDeuda(mCliente.getDeuda());
                return iCliente.save(nuevoRegistro);
            } else
                throw new Exception("No se puede modificar porque el cliente no está registrado");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Eliminar un registro cliente
    public Boolean eliminarCliente(Integer idCliente) throws Exception {
        try {
            Optional<MCliente> registroEncontrado = iCliente.findById(idCliente);
            if (registroEncontrado.isPresent()) {
                iCliente.deleteById(idCliente);
                return true;
            } else {
                throw new Exception("No se pudo eliminar porque el cliente no está registrado");
            }
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }
}
