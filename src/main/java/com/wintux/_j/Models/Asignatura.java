package com.wintux._j.Models;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Asignatura", schema = "pregrado")
public class Asignatura {

    @Id
    @Column(name = "Sigla", length = 6)
    private String Sigla;

    @Column(name = "Titulo", nullable = false, length = 100)
    private String Titulo;

    @Column(name = "Descripcion", columnDefinition = "text")
    private String Descripcion;

    @Column(name = "Creditos")
    private Integer Creditos;

    @ManyToOne
    @JoinColumn(name = "CarreraID")
    private Carrera carrerita;

    @JsonIgnore
    @OneToMany(mappedBy = "asig", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Inscripcion> inscripciones;

    public Set<Inscripcion> getInscripciones() {
        return inscripciones;
    }

    public void setInscripciones(Set<Inscripcion> inscripciones) {
        this.inscripciones = inscripciones;
    }

    public String getSigla() {
        return Sigla;
    }

    public void setSigla(String sigla) {
        Sigla = sigla;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        Titulo = titulo;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }

    public Integer getCreditos() {
        return Creditos;
    }

    public void setCreditos(Integer creditos) {
        Creditos = creditos;
    }

    public Carrera getCarrerita() {
        return carrerita;
    }

    public void setCarrerita(Carrera carrerita) {
        this.carrerita = carrerita;
    }
}