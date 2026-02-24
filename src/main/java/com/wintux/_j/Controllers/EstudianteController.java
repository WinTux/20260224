package com.wintux._j.Controllers;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wintux._j.Models.Estudiante;
import com.wintux._j.Repositorios.EstudianteRepository;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    private final EstudianteRepository repo;

    public EstudianteController(EstudianteRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Estudiante> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Estudiante getById(@PathVariable Integer id) {
        return repo.findById(id).orElseThrow();
    }

    @GetMapping("/estado")
    public List<Estudiante> getByEstado(@RequestParam Boolean estado) {
        return repo.findByEstado(estado);
    }

    @PostMapping
    public Estudiante create(@RequestBody Estudiante est) {
        return repo.save(est);
    }

    @PutMapping("/{id}")
    public Estudiante update(@PathVariable Integer id, @RequestBody Estudiante est) {
        est.setMatricula(id);
        return repo.save(est);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        repo.deleteById(id);
    }
}