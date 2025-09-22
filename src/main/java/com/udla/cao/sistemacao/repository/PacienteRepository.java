package com.udla.cao.sistemacao.repository;

import com.udla.cao.sistemacao.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}
