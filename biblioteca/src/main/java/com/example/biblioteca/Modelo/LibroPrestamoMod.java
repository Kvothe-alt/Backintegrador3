package com.example.biblioteca.Modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "libro_prestamo")
public class LibroPrestamoMod {

    @Id
    @Column(name = "consecutivo")
    private Integer consecutivo;       // PK

    @Column(name = "cod_libro", nullable = false)
    private Integer codLibro;          // FK a libro.cod_libro

    @Column(name = "cod_prestamo", nullable = false)
    private Integer codPrestamo;       // referencia al código del préstamo (no al PK)

    public LibroPrestamoMod() {}

    public LibroPrestamoMod(Integer consecutivo, Integer codLibro, Integer codPrestamo) {
        this.consecutivo = consecutivo;
        this.codLibro = codLibro;
        this.codPrestamo = codPrestamo;
    }

    public Integer getConsecutivo() { return consecutivo; }
    public void setConsecutivo(Integer consecutivo) { this.consecutivo = consecutivo; }

    public Integer getCodLibro() { return codLibro; }
    public void setCodLibro(Integer codLibro) { this.codLibro = codLibro; }

    public Integer getCodPrestamo() { return codPrestamo; }
    public void setCodPrestamo(Integer codPrestamo) { this.codPrestamo = codPrestamo; }
}

