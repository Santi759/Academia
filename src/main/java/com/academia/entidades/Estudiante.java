package com.academia.entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;
import java.util.ArrayList;


@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)

public class Estudiante extends Persona{

    @ToString.Exclude
    @Builder.Default
    private List<Inscripcion> inscripciones = new ArrayList<>();
}
