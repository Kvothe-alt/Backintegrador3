package com.example.biblioteca.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario")
public class UsuarioMod {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ide_usuario")
    private Integer ideUsuario;

    @Column(name = "nom_usuario", length = 70, nullable = false)
    private String nomUsuario;

    @Column(name = "dir_usuario", length = 100, nullable = false)
    private String dirUsuario;

    @Column(name = "tel_usuario", length = 15, nullable = false)
    private String telUsuario;

    @Column(name = "activo", length = 2, nullable = false)
    private String activo;

    // ====== Constructores ======
    public UsuarioMod() {
    }

    public UsuarioMod(Integer ideUsuario, String nomUsuario, String dirUsuario, String telUsuario, String activo) {
        this.ideUsuario = ideUsuario;
        this.nomUsuario = nomUsuario;
        this.dirUsuario = dirUsuario;
        this.telUsuario = telUsuario;
        this.activo = activo;
    }

    // ====== Getters & Setters ======
    public Integer getIdeUsuario() {
        return ideUsuario;
    }

    public void setIdeUsuario(Integer ideUsuario) {
        this.ideUsuario = ideUsuario;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getDirUsuario() {
        return dirUsuario;
    }

    public void setDirUsuario(String dirUsuario) {
        this.dirUsuario = dirUsuario;
    }

    public String getTelUsuario() {
        return telUsuario;
    }

    public void setTelUsuario(String telUsuario) {
        this.telUsuario = telUsuario;
    }

    public String getActivo() {
        return activo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }
}


