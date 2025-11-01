package com.example.biblioteca.Controlador;

import com.example.biblioteca.Modelo.UsuarioMod;
import com.example.biblioteca.Servicio.UsuarioSer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
@Tag(name="Servicio para la gestión de usuarios", description = "Servicios CRUD de usuarios")
public class UsuarioCon {

    @Autowired
    private UsuarioSer usuarioSer;

    @Operation(summary = "Crear usuario")
    @PostMapping
    public ResponseEntity<?> crearUsuario(@RequestBody UsuarioMod usuario) {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.usuarioSer.guardarUsuario(usuario));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @Operation(summary = "Listar usuarios")
    @GetMapping
    public ResponseEntity<?> listarUsuarios() {
        try {
            ArrayList<UsuarioMod> lista = this.usuarioSer.consultarUsuarios();
            return ResponseEntity.ok(lista);
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @Operation(summary = "Obtener usuario por id")
    @GetMapping("/{ideUsuario}")
    public ResponseEntity<?> obtenerUsuario(@PathVariable Integer ideUsuario) {
        try {
            return ResponseEntity.ok(this.usuarioSer.consultaIndividual(ideUsuario));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @Operation(summary = "Actualizar usuario por id")
    @PutMapping("/{ideUsuario}")
    public ResponseEntity<?> actualizarUsuario(@PathVariable Integer ideUsuario, @RequestBody UsuarioMod usuario) {
        try {
            usuario.setIdeUsuario(ideUsuario);
            return ResponseEntity.ok(this.usuarioSer.editarUsuario(usuario));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }

    @Operation(summary = "Eliminar usuario por id")
    @DeleteMapping("/{ideUsuario}")
    public ResponseEntity<?> eliminarUsuario(@PathVariable Integer ideUsuario) {
        try {
            return ResponseEntity.ok(this.usuarioSer.eliminarUsuaro(ideUsuario));
        } catch (Exception error) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.getMessage());
        }
    }
}

