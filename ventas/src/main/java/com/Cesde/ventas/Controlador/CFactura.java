package com.Cesde.ventas.Controlador;

import com.Cesde.ventas.Modelo.MFactura;
import com.Cesde.ventas.Servicio.SFactura;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/facturas")
public class CFactura {

    @Autowired
    SFactura sFactura;

    // Adicionar factura
    @PostMapping
    public ResponseEntity<?> adicionarRegistroFactura(@RequestBody MFactura mFactura) {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sFactura.adicionarRegistroFactura(mFactura));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta general
    @GetMapping
    public ResponseEntity<?> consultaGeneralFacturas() {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sFactura.consultaGeneralFacturas());
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta individual por ID
    @GetMapping("/{idFactura}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable Integer idFactura) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sFactura.consultaIndividualID(idFactura));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta facturas por cliente
    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<?> consultaFacturasPorCliente(@PathVariable Integer idCliente) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sFactura.consultaFacturasPorCliente(idCliente));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Modificar factura
    @PutMapping("/{idFactura}")
    public ResponseEntity<?> modificarFactura(@PathVariable Integer idFactura, @RequestBody MFactura mFactura) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sFactura.modificarFactura(idFactura, mFactura));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Eliminar factura
    @DeleteMapping("/{idFactura}")
    public ResponseEntity<?> eliminarFactura(@PathVariable Integer idFactura) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sFactura.eliminarFactura(idFactura));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
