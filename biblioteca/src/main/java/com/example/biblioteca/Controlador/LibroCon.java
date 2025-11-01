package com.example.biblioteca.Controlador;

import com.example.biblioteca.Modelo.LibroMod;
import com.example.biblioteca.Servicio.LibroSer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/libros")
@CrossOrigin(origins = "*")
@Tag(name="Servicio para la gestión de libros", description = "Servicios CRUD de libros")
public class LibroCon {

    @Autowired
    private LibroSer libroSer;

    @Operation(summary = "Crear libro")
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody LibroMod libro){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(this.libroSer.guardarLibro(libro));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Operation(summary = "Listar libros")
    @GetMapping
    public ResponseEntity<?> listar(){
        try{
            ArrayList<LibroMod> lista = this.libroSer.consultarLibros();
            return ResponseEntity.ok(lista);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Operation(summary = "Obtener libro por id")
    @GetMapping("/{codLibro}")
    public ResponseEntity<?> obtener(@PathVariable Integer codLibro){
        try{
            return ResponseEntity.ok(this.libroSer.consultaIndividual(codLibro));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Operation(summary = "Actualizar libro por id")
    @PutMapping("/{codLibro}")
    public ResponseEntity<?> actualizar(@PathVariable Integer codLibro, @RequestBody LibroMod libro){
        try{
            libro.setCodLibro(codLibro);
            return ResponseEntity.ok(this.libroSer.editarLibro(libro));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @Operation(summary = "Eliminar libro por id")
    @DeleteMapping("/{codLibro}")
    public ResponseEntity<?> eliminar(@PathVariable Integer codLibro){
        try{
            return ResponseEntity.ok(this.libroSer.eliminarLibro(codLibro));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}

