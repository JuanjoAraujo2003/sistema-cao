package com.udla.cao.sistemacao.controller;


import com.udla.cao.sistemacao.model.Paciente;
import com.udla.cao.sistemacao.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) { this.service = service; }

    @GetMapping
    public List<Paciente> listar() {
        return service.listar();
    }

    @PostMapping
    public Paciente crear(@Valid @RequestBody Paciente paciente) {
        return service.crear(paciente);
    }
}
