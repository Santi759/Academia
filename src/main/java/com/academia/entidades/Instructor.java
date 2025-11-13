package com.academia.entidades;

import com.academia.enums.EspecialidadInstructor;
import jakarta.persistence.ManyToOne;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.SuperBuilder;
import lombok.ToString;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;


@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor


public class Instructor extends Persona{
    private EspecialidadInstructor especialidad;
    private Curso curso;

   @ManyToOne
   @JoinColumn(name = "academia_id") // El nombre de la columna en la base de datos
   @ToString.Exclude
   private Academia academia;

}
