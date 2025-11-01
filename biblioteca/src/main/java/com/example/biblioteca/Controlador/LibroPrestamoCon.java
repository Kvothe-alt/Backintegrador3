package com.example.biblioteca.Controlador;

import com.example.biblioteca.Modelo.LibroPrestamoMod;
import com.example.biblioteca.Servicio.LibroPrestamoSer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/libro-prestamos")
@CrossOrigin(origins = "*")
@Tag(name="Servicio para la relación Libro–Préstamo", description = "Servicios CRUD de la relación libro–préstamo")
public class LibroPrestamoCon {

    @Autowired
    private LibroPrestamoSer libroPrestamoSer;

    @Operation(summary = "Crear relación libro–préstamo")
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody LibroPrestamoMod rel){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(this.libroPrestamoSer.guardarLibroPrestamo(rel));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Operation(summary = "Listar relaciones libro–préstamo")
    @GetMapping
    public ResponseEntity<?> listar(){
        try{
            ArrayList<LibroPrestamoMod> lista = this.libroPrestamoSer.consultarLibroPrestamos();
            return ResponseEntity.ok(lista);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Operation(summary = "Obtener relación por consecutivo")
    @GetMapping("/{consecutivo}")
    public ResponseEntity<?> obtener(@PathVariable Integer consecutivo){
        try{
            return ResponseEntity.ok(this.libroPrestamoSer.consultaIndividual(consecutivo));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Operation(summary = "Eliminar relación por consecutivo")
    @DeleteMapping("/{consecutivo}")
    public ResponseEntity<?> eliminar(@PathVariable Integer consecutivo){
        try{
            return ResponseEntity.ok(this.libroPrestamoSer.eliminarLibroPrestamo(consecutivo));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}

