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

import com.wintux._j.Models.Docente;
import com.wintux._j.Repositorios.DocenteRepository;

@RestController
@RequestMapping("/docentes")
public class DocenteController {

    private final DocenteRepository repo;

    public DocenteController(DocenteRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Docente> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Docente getById(@PathVariable Integer id) {
        return repo.findById(id).orElseThrow();
    }

    @GetMapping("/apellido")
    public List<Docente> getByApellido(@RequestParam String apellido) {
        return repo.findByApellido(apellido);
    }

    @PostMapping
    public Docente create(@RequestBody Docente docente) {
        return repo.save(docente);
    }

    @PutMapping("/{id}")
    public Docente update(@PathVariable Integer id, @RequestBody Docente docente) {
        docente.setDocenteID(id);
        return repo.save(docente);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        repo.deleteById(id);
    }
}