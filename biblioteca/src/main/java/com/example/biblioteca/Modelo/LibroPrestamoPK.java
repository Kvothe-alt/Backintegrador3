package com.example.biblioteca.Modelo;

import java.io.Serializable;
public class LibroPrestamoPK implements Serializable {
    Integer codPrestamo;
    Integer codLibro;
    public Integer getCodPrestamo() {
        return codPrestamo;
    }
    public void setCodPrestamo(Integer codPrestamo) {
        this.codPrestamo = codPrestamo;
    }
    public Integer getCodLibro() {
        return codLibro;
    }
    public void setCodLibro(Integer codLibro) {
        this.codLibro = codLibro;
    }
}
