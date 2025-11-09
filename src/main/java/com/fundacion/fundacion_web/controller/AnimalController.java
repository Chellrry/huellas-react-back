package com.fundacion.fundacion_web.controller;

import com.fundacion.fundacion_web.model.Animal;
import com.fundacion.fundacion_web.repository.AnimalRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/animales")
@CrossOrigin(origins = "http://localhost:5173") // Puerto del frontend
public class AnimalController {

    private final AnimalRepository animalRepository;

    public AnimalController(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }

    @GetMapping
    public List<Animal> obtenerAnimales() {
        return animalRepository.findAll();
    }

    @PostMapping
    public Animal agregarAnimal(@RequestBody Animal animal) {
        return animalRepository.save(animal);
    }
}
