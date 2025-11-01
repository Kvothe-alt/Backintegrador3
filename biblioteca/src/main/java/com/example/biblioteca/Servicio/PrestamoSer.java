package com.example.biblioteca.Servicio;

import com.example.biblioteca.Modelo.PrestamoMod;
import com.example.biblioteca.Repositorio.IPrestamoRep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class PrestamoSer {

    @Autowired
    private IPrestamoRep iPrestamoRep;

    // CREATE
    public PrestamoMod guardarPrestamo(PrestamoMod prestamo) throws Exception {
        try {
            return this.iPrestamoRep.save(prestamo);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // READ ALL
    public ArrayList<PrestamoMod> consultarPrestamos() throws Exception {
        try {
            return new ArrayList<>(this.iPrestamoRep.findAll());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // READ ONE (usa prestamo_pk como ID)
    public PrestamoMod consultaIndividual(Integer idPrestamoPk) throws Exception {
        try {
            Optional<PrestamoMod> encontrado = this.iPrestamoRep.findById(idPrestamoPk);
            if (encontrado.isPresent()) {
                return encontrado.get();
            } else {
                throw new Exception("Préstamo no encontrado");
            }
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // UPDATE (requiere traer el prestamo_pk dentro del objeto)
    public PrestamoMod editarPrestamo(PrestamoMod prestamo) throws Exception {
        try {
            Integer id = prestamo.getPrestamoPk();
            if (id == null) throw new Exception("prestamoPk es obligatorio para editar");
            if (!this.iPrestamoRep.existsById(id)) throw new Exception("Préstamo no encontrado");
            return this.iPrestamoRep.save(prestamo);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // DELETE (por prestamo_pk)
    public Boolean eliminarPrestamo(Integer idPrestamoPk) throws Exception {
        try {
            Optional<PrestamoMod> encontrado = this.iPrestamoRep.findById(idPrestamoPk);
            if (encontrado.isPresent()) {
                this.iPrestamoRep.deleteById(idPrestamoPk);
                return true;
            } else {
                throw new Exception("Préstamo no encontrado");
            }
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
}

