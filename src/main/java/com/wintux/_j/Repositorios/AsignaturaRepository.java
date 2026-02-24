package com.wintux._j.Repositorios;
import org.springframework.data.jpa.repository.JpaRepository;
import com.wintux._j.Models.Asignatura;
import java.util.List;

public interface AsignaturaRepository extends JpaRepository<Asignatura, String> {

    List<Asignatura> findByCreditos(Integer creditos);

}