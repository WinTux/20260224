package com.wintux._j.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wintux._j.Models.Docente;
import java.util.List;

public interface DocenteRepository extends JpaRepository<Docente, Integer> {

    List<Docente> findByApellido(String apellido);

}