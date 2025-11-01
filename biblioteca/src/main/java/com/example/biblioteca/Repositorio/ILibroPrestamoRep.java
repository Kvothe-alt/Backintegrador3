package com.example.biblioteca.Repositorio;

import com.example.biblioteca.Modelo.LibroPrestamoMod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ILibroPrestamoRep extends JpaRepository<LibroPrestamoMod, Integer> {
    List<LibroPrestamoMod> findByCodPrestamo(Integer codPrestamo);
    List<LibroPrestamoMod> findByCodLibro(Integer codLibro);
}

