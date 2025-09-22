package com.udla.cao.sistemacao.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor  @AllArgsConstructor
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank private String nombres;
    @NotBlank private String apellidos;

    @NotBlank @Size(min = 8, max = 20)
    private String cedula;

    @Email private String correo;

    @Size(min = 7, max = 20)
    private String telefono;
}
