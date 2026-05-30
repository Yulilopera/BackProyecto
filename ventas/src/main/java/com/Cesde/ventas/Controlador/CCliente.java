package com.Cesde.ventas.Controlador;

import com.Cesde.ventas.Modelo.MCliente;
import com.Cesde.ventas.Servicio.SCliente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes")
public class CCliente {

    @Autowired
    SCliente sCliente;

    // Adicionar un registro cliente
    @PostMapping
    public ResponseEntity<?> adicionarRegistroCliente(@RequestBody MCliente mCliente) {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sCliente.adicionarRegistroCliente(mCliente));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta de todos los clientes
    @GetMapping
    public ResponseEntity<?> consultaGeneralClientes() {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sCliente.consultaGeneralClientes());
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta individual por ID
    @GetMapping("/{idCliente}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable Integer idCliente) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sCliente.consultaIndividualID(idCliente));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Consulta individual por nombre
    @GetMapping("/nombre/{cliente}")
    public ResponseEntity<?> consultaIndividualNombre(@PathVariable String cliente) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sCliente.consultaIndividualNombre(cliente));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Modificar un registro cliente
    @PutMapping("/{idCliente}")
    public ResponseEntity<?> modificarCliente(@PathVariable Integer idCliente, @RequestBody MCliente mCliente) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sCliente.modificarCliente(idCliente, mCliente));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    // Eliminar un registro cliente
    @DeleteMapping("/{idCliente}")
    public ResponseEntity<?> eliminarCliente(@PathVariable Integer idCliente) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sCliente.eliminarCliente(idCliente));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
