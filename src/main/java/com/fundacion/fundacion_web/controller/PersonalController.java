package com.fundacion.fundacion_web.controller;

import com.fundacion.fundacion_web.model.Personal;
import com.fundacion.fundacion_web.repository.PersonalRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personal")
@CrossOrigin(origins = "http://localhost:5173") // puerto donde corre tu React
public class PersonalController {

    private final PersonalRepository personalRepository;

    public PersonalController(PersonalRepository personalRepository) {
        this.personalRepository = personalRepository;
    }

    @GetMapping
    public List<Personal> listarPersonal() {
        return personalRepository.findAll();
    }

    @PostMapping
    public Personal agregarPersonal(@RequestBody Personal personal) {
        return personalRepository.save(personal);
    }
}
