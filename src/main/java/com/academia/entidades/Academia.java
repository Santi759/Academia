package com.academia.entidades;

import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.ArrayList;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Academia {
    private int id;
    private String nombre;
    private String direccion;
    @Builder.Default
    @ToString.Exclude
    private List<Curso> cursos = new ArrayList<>();
    @Builder.Default
    private List<Instructor> instructores = new ArrayList<>();

    public void agregarCurso(Curso curso){
        //Logica para añadir el curso a la lista de la academia
        this.cursos.add(curso);
        //Logica para establecer la referencia de la academia en el curso
        curso.setAcademia(this);
    }

    public Curso buscarCursoPorNombre(String nombre){
        //Logica para buscar un curso en la Lista
        for (Curso curso : cursos){
            if (curso.getNombre().equals(nombre)){
                return curso;
            }
        }
        return null; //si no se encuentra el curso devuelve null
    }
    public void asignarInstructor(Instructor instructor){

        this.instructores.add(instructor);
        instructor.setAcademia(this);
    }
}
