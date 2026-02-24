package com.wintux._j.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wintux._j.Models.Carrera;
import java.util.List;

public interface CarreraRepository extends JpaRepository<Carrera, Integer> {

    List<Carrera> findByNombreContaining(String nombre);
    List<Carrera> findByEdificioOrderByEdificio(String edi);

}