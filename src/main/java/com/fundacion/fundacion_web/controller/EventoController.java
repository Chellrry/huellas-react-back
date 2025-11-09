package com.fundacion.fundacion_web.controller;

import com.fundacion.fundacion_web.model.Evento;
import com.fundacion.fundacion_web.repository.EventoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@CrossOrigin(origins = "http://localhost:5173") //puerto de React
public class EventoController {

    private final EventoRepository eventoRepository;

    public EventoController(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    @GetMapping
    public List<Evento> obtenerEventos() {
        return eventoRepository.findAll();
    }

    @PostMapping
    public Evento crearEvento(@RequestBody Evento evento) {
        return eventoRepository.save(evento);
    }
}
