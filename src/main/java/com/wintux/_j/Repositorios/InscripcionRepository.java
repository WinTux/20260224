package com.wintux._j.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wintux._j.Models.Inscripcion;
import java.util.List;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Integer> {

    List<Inscripcion> findByCalificacionGreaterThan(Double nota);

}