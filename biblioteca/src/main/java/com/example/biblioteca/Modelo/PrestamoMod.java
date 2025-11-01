package com.example.biblioteca.Modelo;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "prestamo")
public class PrestamoMod {

    // PK real en BD
    @Id
    @Column(name = "prestamo_pk")
    private Integer prestamoPk;

    // Código “externo” o visible del préstamo (no-PK)
    @Column(name = "cod_prestamo", nullable = false)
    private Integer codPrestamo;

    @Column(name = "ide_usuario", nullable = false)
    private Integer ideUsuario;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @Column(name = "activo", length = 2, nullable = false)
    private String activo;

    public PrestamoMod() {}

    public PrestamoMod(Integer prestamoPk, Integer codPrestamo, Integer ideUsuario, LocalDate fecha, String activo) {
        this.prestamoPk = prestamoPk;
        this.codPrestamo = codPrestamo;
        this.ideUsuario = ideUsuario;
        this.fecha = fecha;
        this.activo = activo;
    }

    public Integer getPrestamoPk() { return prestamoPk; }
    public void setPrestamoPk(Integer prestamoPk) { this.prestamoPk = prestamoPk; }

    public Integer getCodPrestamo() { return codPrestamo; }
    public void setCodPrestamo(Integer codPrestamo) { this.codPrestamo = codPrestamo; }

    public Integer getIdeUsuario() { return ideUsuario; }
    public void setIdeUsuario(Integer ideUsuario) { this.ideUsuario = ideUsuario; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }
}

