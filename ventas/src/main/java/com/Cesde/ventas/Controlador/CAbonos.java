package com.Cesde.ventas.Controlador;

import com.Cesde.ventas.Modelo.MAbonos;
import com.Cesde.ventas.Servicio.SAbonos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/abonos")
public class CAbonos {

    @Autowired
    SAbonos sAbonos;

    // Adicionar abono
    @PostMapping
    public ResponseEntity<?> adicionarRegistroAbono(@RequestBody MAbonos mAbonos) {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sAbonos.adicionarRegistroAbono(mAbonos));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta general
    @GetMapping
    public ResponseEntity<?> consultaGeneralAbonos() {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sAbonos.consultaGeneralAbonos());
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta individual por ID
    @GetMapping("/{idAbonos}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable Integer idAbonos) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sAbonos.consultaIndividualID(idAbonos));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta abonos por cliente
    @GetMapping("/cliente/{cliente}")
    public ResponseEntity<?> consultaPorCliente(@PathVariable Integer cliente) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sAbonos.consultaPorCliente(cliente));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta abonos por factura
    @GetMapping("/factura/{factura}")
    public ResponseEntity<?> consultaPorFactura(@PathVariable Integer factura) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sAbonos.consultaPorFactura(factura));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Modificar abono
    @PutMapping("/{idAbonos}")
    public ResponseEntity<?> modificarAbono(@PathVariable Integer idAbonos, @RequestBody MAbonos mAbonos) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sAbonos.modificarAbono(idAbonos, mAbonos));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Eliminar abono
    @DeleteMapping("/{idAbonos}")
    public ResponseEntity<?> eliminarAbono(@PathVariable Integer idAbonos) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sAbonos.eliminarAbono(idAbonos));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
