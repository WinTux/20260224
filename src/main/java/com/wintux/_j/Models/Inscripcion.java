package com.wintux._j.Models;


import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "Inscripcion", schema = "pregrado")
public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "InscripcionID")
    private int InscripcionID;

    @Column(name = "FechaInscripcion")
    private LocalDate FechaInscripcion;

    @Column(name = "Calificacion", precision = 3, scale = 2)
    private BigDecimal Calificacion;

    @ManyToOne
    @JoinColumn(name = "AsignaturaID")
    private Asignatura asig;

    @ManyToOne
    @JoinColumn(name = "EstudianteID")
    private Estudiante est;

    // getters y setters
    public int getInscripcionID() {
        return InscripcionID;
    }

    public void setInscripcionID(int inscripcionID) {
        InscripcionID = inscripcionID;
    }

    public LocalDate getFechaInscripcion() {
        return FechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        FechaInscripcion = fechaInscripcion;
    }

    public BigDecimal getCalificacion() {
        return Calificacion;
    }

    public void setCalificacion(BigDecimal calificacion) {
        Calificacion = calificacion;
    }

    public Asignatura getAsig() {
        return asig;
    }

    public void setAsig(Asignatura asig) {
        this.asig = asig;
    }

    public Estudiante getEst() {
        return est;
    }

    public void setEst(Estudiante est) {
        this.est = est;
    }
}