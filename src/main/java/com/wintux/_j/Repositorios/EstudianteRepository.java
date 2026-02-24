package com.wintux._j.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wintux._j.Models.Estudiante;
import java.util.List;

public interface EstudianteRepository extends JpaRepository<Estudiante, Integer> {

    List<Estudiante> findByEstado(Boolean estado);

}