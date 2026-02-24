package com.wintux._j.Controllers;


import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.wintux._j.Models.Carrera;
import com.wintux._j.Repositorios.CarreraRepository;

@RestController
@RequestMapping("/carreras")
public class CarreraController {

    private final CarreraRepository repo;

    public CarreraController(CarreraRepository repo) {
        this.repo = repo;
    }

    // GET todos
    @GetMapping
    public List<Carrera> getAll() {
        return repo.findAll();
    }

    // GET por id
    @GetMapping("/{id}")
    public Carrera getById(@PathVariable Integer id) {
        return repo.findById(id).orElseThrow();
    }

    // GET por nombre
    @GetMapping("/buscar")
    public List<Carrera> getByNombre(@RequestParam String nombre) {
        return repo.findByNombreContaining(nombre);
    }

    // POST
    @PostMapping
    public Carrera create(@RequestBody Carrera carrera) {
        return repo.save(carrera);
    }

    // PUT
    @PutMapping("/{id}")
    public Carrera update(@PathVariable Integer id, @RequestBody Carrera carrera) {
        carrera.setCarreraID(id);
        return repo.save(carrera);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        repo.deleteById(id);
    }
}