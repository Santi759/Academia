package com.academia.entidades;

import com.academia.interfaces.Registrable;
import lombok.*;

import java.time.LocalDate;
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Inscripcion implements Registrable {
    private int id;
    private LocalDate fecha;
    @ToString.Exclude
    private Estudiante estudiante;
    private Curso curso;

    @Override
    public void registrar(){
        System.out.println("Se ha registrado la inscripción con ID " +this.id+ " Estudiante: " +this.getEstudiante()+ " Curso: "+this.getCurso());
        System.out.println("Fecha de inscripcion: " +this.fecha);
    }
}
