package com.example.biblioteca.Servicio;

import com.example.biblioteca.Modelo.LibroPrestamoMod;
import com.example.biblioteca.Repositorio.ILibroPrestamoRep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class LibroPrestamoSer {

    @Autowired
    private ILibroPrestamoRep iLibroPrestamoRep;

    // CREATE
    public LibroPrestamoMod guardarLibroPrestamo(LibroPrestamoMod rel) throws Exception {
        try {
            return this.iLibroPrestamoRep.save(rel);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // READ ALL
    public ArrayList<LibroPrestamoMod> consultarLibroPrestamos() throws Exception {
        try {
            return new ArrayList<>(this.iLibroPrestamoRep.findAll());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // READ ONE
    public LibroPrestamoMod consultaIndividual(Integer consecutivo) throws Exception {
        try {
            Optional<LibroPrestamoMod> encontrado = this.iLibroPrestamoRep.findById(consecutivo);
            if (encontrado.isPresent()) {
                return encontrado.get();
            } else {
                throw new Exception("Relación libro–préstamo no encontrada");
            }
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // DELETE
    public Boolean eliminarLibroPrestamo(Integer consecutivo) throws Exception {
        try {
            if (this.iLibroPrestamoRep.existsById(consecutivo)) {
                this.iLibroPrestamoRep.deleteById(consecutivo);
                return true;
            } else {
                throw new Exception("Relación libro–préstamo no encontrada");
            }
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
}


