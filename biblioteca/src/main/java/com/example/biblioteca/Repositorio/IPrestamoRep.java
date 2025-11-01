package com.example.biblioteca.Repositorio;

import com.example.biblioteca.Modelo.PrestamoMod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IPrestamoRep extends JpaRepository<PrestamoMod, Integer> {
    // Búsquedas útiles
    List<PrestamoMod> findByIdeUsuario(Integer ideUsuario);
    List<PrestamoMod> findByCodPrestamo(Integer codPrestamo);
}

