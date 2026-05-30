package com.Cesde.ventas.Controlador;

import com.Cesde.ventas.Modelo.MDetalleFactura;
import com.Cesde.ventas.Servicio.SDetalleFactura;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/detallefactura")
public class CDetalleFactura {

    @Autowired
    SDetalleFactura sDetalleFactura;

    // Adicionar detalle factura
    @PostMapping
    public ResponseEntity<?> adicionarRegistroDetalleFactura(@RequestBody MDetalleFactura mDetalleFactura) {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sDetalleFactura.adicionarRegistroDetalleFactura(mDetalleFactura));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta general
    @GetMapping
    public ResponseEntity<?> consultaGeneralDetalleFactura() {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sDetalleFactura.consultaGeneralDetalleFactura());
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta individual por ID
    @GetMapping("/{idConsecutivo}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable Integer idConsecutivo) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sDetalleFactura.consultaIndividualID(idConsecutivo));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta por factura
    @GetMapping("/factura/{factura}")
    public ResponseEntity<?> consultaPorFactura(@PathVariable Integer factura) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sDetalleFactura.consultaPorFactura(factura));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Modificar detalle factura
    @PutMapping("/{idConsecutivo}")
    public ResponseEntity<?> modificarDetalleFactura(@PathVariable Integer idConsecutivo, @RequestBody MDetalleFactura mDetalleFactura) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sDetalleFactura.modificarDetalleFactura(idConsecutivo, mDetalleFactura));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Eliminar detalle factura
    @DeleteMapping("/{idConsecutivo}")
    public ResponseEntity<?> eliminarDetalleFactura(@PathVariable Integer idConsecutivo) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sDetalleFactura.eliminarDetalleFactura(idConsecutivo));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
