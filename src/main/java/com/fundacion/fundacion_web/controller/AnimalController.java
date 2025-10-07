package com.fundacion.fundacion_web.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.fundacion.fundacion_web.model.Animal;
import com.fundacion.fundacion_web.repository.AnimalRepository;

@RestController
@RequestMapping("/api/animales")
@CrossOrigin(origins = "*") // conecta desde el frontend
public class AnimalController {

    @Autowired
    private AnimalRepository animalRepository;

    @GetMapping
    public List<Animal> listar() {
        return animalRepository.findAll();
    }

    @PostMapping
    public Animal registrar(@RequestBody Animal animal) {
        return animalRepository.save(animal);
    }
}
