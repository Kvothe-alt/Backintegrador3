package com.example.biblioteca.Repositorio;

import com.example.biblioteca.Modelo.UsuarioMod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface IUsuarioRep extends JpaRepository<UsuarioMod,Integer> {
    List<UsuarioMod> findByNomUsuarioIgnoreCase(String nomUsuario);
}
