package com.example.biblioteca.Controlador;

import com.example.biblioteca.Modelo.PrestamoMod;
import com.example.biblioteca.Servicio.PrestamoSer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/prestamos")
@CrossOrigin(origins = "*")
@Tag(name="Servicio para la gestión de préstamos", description = "Servicios CRUD de préstamos")
public class PrestamoCon {

    @Autowired
    private PrestamoSer prestamoSer;

    @Operation(summary = "Crear préstamo")
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody PrestamoMod prestamo){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(this.prestamoSer.guardarPrestamo(prestamo));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Operation(summary = "Listar préstamos")
    @GetMapping
    public ResponseEntity<?> listar(){
        try{
            ArrayList<PrestamoMod> lista = this.prestamoSer.consultarPrestamos();
            return ResponseEntity.ok(lista);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Operation(summary = "Obtener préstamo por id")
    @GetMapping("/{prestamoPk}")
    public ResponseEntity<?> obtener(@PathVariable Integer codPrestamo){
        try{
            return ResponseEntity.ok(this.prestamoSer.consultaIndividual(codPrestamo));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Operation(summary = "Actualizar préstamo por id")
    @PutMapping("/{prestamoPk}")
    public ResponseEntity<?> actualizar(@PathVariable Integer codPrestamo, @RequestBody PrestamoMod prestamo){
        try{
            prestamo.setCodPrestamo(codPrestamo);
            return ResponseEntity.ok(this.prestamoSer.editarPrestamo(prestamo));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Operation(summary = "Eliminar préstamo por id")
    @DeleteMapping("/{prestamoPk}")
    public ResponseEntity<?> eliminar(@PathVariable Integer codPrestamo){
        try{
            return ResponseEntity.ok(this.prestamoSer.eliminarPrestamo(codPrestamo));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}

