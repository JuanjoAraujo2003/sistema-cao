package com.udla.cao.sistemacao.service;

import org.springframework.stereotype.Service;
import com.udla.cao.sistemacao.repository.PacienteRepository;
import com.udla.cao.sistemacao.model.Paciente;

import java.util.List;


@Service
public class PacienteService {
    private final PacienteRepository repo;

    public PacienteService(PacienteRepository repo) { this.repo = repo; }

    public List<Paciente> listar() { return repo.findAll(); }

    public Paciente crear(Paciente p) { return repo.save(p); }
}

