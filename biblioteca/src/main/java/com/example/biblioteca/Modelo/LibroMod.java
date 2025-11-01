package com.example.biblioteca.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "libro")
public class LibroMod {

    @Id
    @Column(name = "cod_libro")
    private Integer codLibro;

    @Column(name = "titulo_libro", length = 100, nullable = false)
    private String tituloLibro;

    @Column(name = "autor_libro", length = 100, nullable = false)
    private String autorLibro;

    @Column(name = "anio_publicacion", length = 4, nullable = false)
    private String anioPublicacion;

    @Column(name = "editorial", length = 100, nullable = false)
    private String editorial;

    @Column(name = "genero", length = 50, nullable = false)
    private String genero;

    public LibroMod() {
    }

    public LibroMod(Integer codLibro, String tituloLibro, String autorLibro, String anioPublicacion, String editorial, String genero) {
        this.codLibro = codLibro;
        this.tituloLibro = tituloLibro;
        this.autorLibro = autorLibro;
        this.anioPublicacion = anioPublicacion;
        this.editorial = editorial;
        this.genero = genero;
    }

    public Integer getCodLibro() {
        return codLibro;
    }

    public void setCodLibro(Integer codLibro) {
        this.codLibro = codLibro;
    }

    public String getTituloLibro() {
        return tituloLibro;
    }

    public void setTituloLibro(String tituloLibro) {
        this.tituloLibro = tituloLibro;
    }

    public String getAutorLibro() {
        return autorLibro;
    }

    public void setAutorLibro(String autorLibro) {
        this.autorLibro = autorLibro;
    }

    public String getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(String anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}


