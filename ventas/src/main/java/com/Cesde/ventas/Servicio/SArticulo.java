package com.Cesde.ventas.Servicio;

import com.Cesde.ventas.Modelo.MArticulo;
import com.Cesde.ventas.Repositorio.IArticulo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SArticulo {

    @Autowired
    IArticulo iArticulo;

    public SArticulo(IArticulo iArticulo) {
        this.iArticulo = iArticulo;
    }

    // Adicionar un registro articulo
    public MArticulo adicionarRegistroArticulo(MArticulo mArticulo) throws Exception {
        try {
            return iArticulo.save(mArticulo);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta general
    public List<MArticulo> consultaGeneralArticulos() throws Exception {
        try {
            return iArticulo.findAll();
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta individual por ID
    public MArticulo consultaIndividualID(Integer idArticulo) throws Exception {
        try {
            Optional<MArticulo> registroEncontrado = iArticulo.findById(idArticulo);
            if (registroEncontrado.isPresent())
                return registroEncontrado.get();
            else
                throw new Exception("Artículo no registrado");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Consulta por nombre
    public List<MArticulo> consultaIndividualNombre(String articulo) throws Exception {
        try {
            return iArticulo.findByArticulo(articulo);
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Modificar articulo
    public MArticulo modificarArticulo(Integer idArticulo, MArticulo mArticulo) throws Exception {
        try {
            Optional<MArticulo> registroEncontrado = iArticulo.findById(idArticulo);
            if (registroEncontrado.isPresent()) {
                MArticulo nuevoRegistro = registroEncontrado.get();
                nuevoRegistro.setArticulo(mArticulo.getArticulo());
                nuevoRegistro.setValorNeto(mArticulo.getValorNeto());
                nuevoRegistro.setValorCobrado(mArticulo.getValorCobrado());
                nuevoRegistro.setGanacia(mArticulo.getGanacia());
                return iArticulo.save(nuevoRegistro);
            } else
                throw new Exception("No se puede modificar porque el artículo no está registrado");
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    // Eliminar articulo
    public Boolean eliminarArticulo(Integer idArticulo) throws Exception {
        try {
            Optional<MArticulo> registroEncontrado = iArticulo.findById(idArticulo);
            if (registroEncontrado.isPresent()) {
                iArticulo.deleteById(idArticulo);
                return true;
            } else {
                throw new Exception("No se pudo eliminar porque el artículo no está registrado");
            }
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }
}
