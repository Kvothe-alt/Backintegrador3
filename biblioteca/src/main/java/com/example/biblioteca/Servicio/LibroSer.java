package com.example.biblioteca.Servicio;

import com.example.biblioteca.Modelo.LibroMod;
import com.example.biblioteca.Repositorio.ILibroRep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class LibroSer {

    @Autowired
    private ILibroRep iLibroRep;

    // CREATE
    public LibroMod guardarLibro(LibroMod libro) throws Exception {
        try {
            return this.iLibroRep.save(libro);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // READ ALL
    public ArrayList<LibroMod> consultarLibros() throws Exception {
        try {
            return new ArrayList<>(this.iLibroRep.findAll());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // READ ONE
    public LibroMod consultaIndividual(Integer codLibro) throws Exception {
        try {
            Optional<LibroMod> encontrado = this.iLibroRep.findById(codLibro);
            if (encontrado.isPresent()) {
                return encontrado.get();
            } else {
                throw new Exception("Libro no encontrado");
            }
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // UPDATE
    public LibroMod editarLibro(LibroMod libro) throws Exception {
        try {
            Integer id = libro.getCodLibro();
            if (id == null) throw new Exception("codLibro es obligatorio para editar");
            if (!this.iLibroRep.existsById(id)) throw new Exception("Libro no encontrado");
            return this.iLibroRep.save(libro);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // DELETE
    public Boolean eliminarLibro(Integer codLibro) throws Exception {
        try {
            Optional<LibroMod> encontrado = this.iLibroRep.findById(codLibro);
            if (encontrado.isPresent()) {
                this.iLibroRep.deleteById(codLibro);
                return true;
            } else {
                throw new Exception("Libro no encontrado");
            }
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
}

