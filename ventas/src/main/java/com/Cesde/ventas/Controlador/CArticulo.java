package com.Cesde.ventas.Controlador;

import com.Cesde.ventas.Modelo.MArticulo;
import com.Cesde.ventas.Servicio.SArticulo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/articulos")
public class CArticulo {

    @Autowired
    SArticulo sArticulo;

    // Adicionar articulo
    @PostMapping
    public ResponseEntity<?> adicionarRegistroArticulo(@RequestBody MArticulo mArticulo) {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sArticulo.adicionarRegistroArticulo(mArticulo));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta general
    @GetMapping
    public ResponseEntity<?> consultaGeneralArticulos() {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sArticulo.consultaGeneralArticulos());
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta individual por ID
    @GetMapping("/{idArticulo}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable Integer idArticulo) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sArticulo.consultaIndividualID(idArticulo));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta por nombre
    @GetMapping("/nombre/{articulo}")
    public ResponseEntity<?> consultaIndividualNombre(@PathVariable String articulo) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sArticulo.consultaIndividualNombre(articulo));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Modificar articulo
    @PutMapping("/{idArticulo}")
    public ResponseEntity<?> modificarArticulo(@PathVariable Integer idArticulo, @RequestBody MArticulo mArticulo) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sArticulo.modificarArticulo(idArticulo, mArticulo));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Eliminar articulo
    @DeleteMapping("/{idArticulo}")
    public ResponseEntity<?> eliminarArticulo(@PathVariable Integer idArticulo) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sArticulo.eliminarArticulo(idArticulo));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
