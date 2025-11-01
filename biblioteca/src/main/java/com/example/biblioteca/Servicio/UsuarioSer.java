package com.example.biblioteca.Servicio;

import com.example.biblioteca.Modelo.UsuarioMod;
import com.example.biblioteca.Repositorio.IUsuarioRep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class UsuarioSer {

    @Autowired
    private IUsuarioRep iUsuarioRep;

    // CREATE
    public UsuarioMod guardarUsuario(UsuarioMod usuario) throws Exception {
        try {
            usuario.setIdeUsuario(null);

            return this.iUsuarioRep.save(usuario);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }


    // READ ALL
    public ArrayList<UsuarioMod> consultarUsuarios() throws Exception {
        try {
            return new ArrayList<>(this.iUsuarioRep.findAll());
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // READ ONE
    public UsuarioMod consultaIndividual(Integer idUsuario) throws Exception {
        try {
            Optional<UsuarioMod> encontrado = this.iUsuarioRep.findById(idUsuario);
            if (encontrado.isPresent()) {
                return encontrado.get();
            } else {
                throw new Exception("Usuario no encontrado");
            }
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // UPDATE (requiere que el objeto traiga el id en setIdeUsuario)
    public UsuarioMod editarUsuario(UsuarioMod usuario) throws Exception {
        try {
            Integer id = usuario.getIdeUsuario();
            if (id == null) throw new Exception("ideUsuario es obligatorio para editar");
            if (!this.iUsuarioRep.existsById(id)) throw new Exception("Usuario no encontrado");
            return this.iUsuarioRep.save(usuario);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    // DELETE
    public Boolean eliminarUsuaro(Integer idUsuario) throws Exception {
        try {
            Optional<UsuarioMod> usuarioEncontrado = this.iUsuarioRep.findById(idUsuario);
            if (usuarioEncontrado.isPresent()) {
                this.iUsuarioRep.deleteById(idUsuario);
                return true;
            } else {
                throw new Exception("Usuario no encontrado");
            }
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }
}


