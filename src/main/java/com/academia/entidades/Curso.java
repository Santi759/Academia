package com.academia.entidades;

import com.academia.enums.NivelCurso;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.ToString;


import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor


public class Curso {
    private int id;
    private String nombre;
    private int duracionHoras;
    private NivelCurso nivel;

    @ToString.Exclude
    private Academia academia;

    private Instructor instructor;

    @Builder.Default
    private List<Modulo> modulos = new ArrayList<>(); // Inicializo la lista
    @Builder.Default
    private List<Inscripcion> inscripciones = new ArrayList<>();

    //Método para crear y agregar un módulo
    public void agregarModulo(int id, String titulo, String contenido){
        Modulo nuevoModulo = new Modulo(id,titulo,contenido);
        this.modulos.add(nuevoModulo);
    }


    //Método para listar los módulos del curso

    public void listarModulos(){
        System.out.println("Módulos del curso " +this.getNombre()+": ");
        if (modulos != null && !modulos.isEmpty()){
            for (Modulo modulo : modulos){
                System.out.println("-- "+modulo.getTitulo());
            }
        }else {
            System.out.println("No hay módulos registrados para este curso");
        }
    }
}
