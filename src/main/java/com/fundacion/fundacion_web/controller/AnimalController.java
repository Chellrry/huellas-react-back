package com.fundacion.fundacion_web.controller;

import com.fundacion.fundacion_web.model.Animal;
import com.fundacion.fundacion_web.repository.AnimalRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/animales")
public class AnimalController {

    private final AnimalRepository repository;

    public AnimalController(AnimalRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Animal> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Animal insertar(@RequestBody Animal animal) {
        return repository.save(animal);
    }

    @PutMapping("/{id}")
    public Animal actualizar(@PathVariable int id, @RequestBody Animal animal) {
        animal.setId(id);
        return repository.save(animal);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        repository.deleteById(id);
    }
}
