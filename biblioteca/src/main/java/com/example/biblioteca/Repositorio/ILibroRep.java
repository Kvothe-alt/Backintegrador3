package com.example.biblioteca.Repositorio;

import com.example.biblioteca.Modelo.LibroMod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ILibroRep extends JpaRepository<LibroMod, Integer> {
}

