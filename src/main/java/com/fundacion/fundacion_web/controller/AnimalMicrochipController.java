package com.fundacion.fundacion_web.controller;

import com.fundacion.fundacion_web.model.AnimalMicrochip;
import com.fundacion.fundacion_web.repository.AnimalMicrochipRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/microchipados")
@CrossOrigin(origins = "http://localhost:5173")
public class AnimalMicrochipController {

    private final AnimalMicrochipRepository repository;

    public AnimalMicrochipController(AnimalMicrochipRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<AnimalMicrochip> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public AnimalMicrochip addAnimal(@RequestBody AnimalMicrochip animal) {
        return repository.save(animal);
    }
}
