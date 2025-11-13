package com.academia;

import com.academia.entidades.*;
import com.academia.enums.NivelCurso;
import com.academia.enums.EspecialidadInstructor;
import com.academia.persistenciab.AcademiaDAO;


import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AcademiaDAO academiaDAO = new AcademiaDAO();
        // Instanciacion de objetos con @Builder

        //1. Academia
        Academia miAcademia = Academia.builder()
                .id(1)
                .nombre("Academia de Programación")
                .direccion("Reconquista 912")
                .build();

        //Se guarda la academia una sola vez
        academiaDAO.guardarAcademia(miAcademia);


        //2. Instructores
        Instructor instructor1 = Instructor.builder()
                .id(1)
                .nombre("Ignacio García")
                .email("ignaciongarcia@exampli.com")
                .especialidad(EspecialidadInstructor.PROGRAMACION)
                .build();
        Instructor instructor2 = Instructor.builder()
                .id(2)
                .nombre("Maria Victoria Nieves")
                .email("marianieves@gmail.com")
                .especialidad(EspecialidadInstructor.DISENO)
                .build();
        Instructor instructor3 = Instructor.builder()
                .id(3)
                .nombre("Victor Ruiz")
                .email("victor955@gmail.com")
                .especialidad(EspecialidadInstructor.DATOS)
                .build();


        //3. Cursos (con un instructor asignado)
        Curso cursoJava = Curso.builder()
                .id(101)
                .nombre("Java Avanzado")
                .duracionHoras(56)
                .nivel(NivelCurso.AVANZADO)
                .instructor(instructor1)
                .build();
        Curso cursoDiseno = Curso.builder()
                .id(102)
                .nombre("FRONTEND")
                .duracionHoras(35)
                .nivel(NivelCurso.BASICO)
                .instructor(instructor2)
                .build();
        Curso cursoDataScience = Curso.builder()
                .id(103)
                .nombre("Data Science")
                .duracionHoras(56)
                .nivel(NivelCurso.INTERMEDIO)
                .instructor(instructor3)
                .build();
        //4. Módulos por curso llamando al método de la clase Curso (Composicion)
        cursoJava.agregarModulo(1, "Programación Orientada a Objetos(POO)", "Contenido Módulo 1");
        cursoDiseno.agregarModulo(2, "JAVASCRIPT", "Contenido módulo 2");
        cursoDataScience.agregarModulo(3, "Machine Learning", "Contenido módulo 3");

        //5. Estudiante
        Estudiante estudiante1 = Estudiante.builder()
                .id(50)
                .nombre("Amparo Gatica")
                .email("amaparogatica@example.com")
                .build();
        Estudiante estudiante2 = Estudiante.builder()
                .id(523)
                .nombre("Marcos Acuña")
                .email("marcosacuña@example.com")
                .build();
        Estudiante estudiante3 = Estudiante.builder()
                .id(25)
                .nombre("Alejo Acosta")
                .email("alejoAcosta@example.com")
                .build();

        //6. Inscripciones
        Inscripcion inscripcion1 = Inscripcion.builder()
                .id(85)
                .fecha(LocalDate.now())
                .estudiante(estudiante1)
                .curso(cursoJava)
                .build();
        Inscripcion inscripcion2 = Inscripcion.builder()
                .id(96)
                .fecha(LocalDate.now())
                .estudiante(estudiante2)
                .curso(cursoDiseno)
                .build();
        Inscripcion inscripcion3 = Inscripcion.builder()
                .id(305)
                .fecha(LocalDate.now())
                .estudiante(estudiante3)
                .curso(cursoDataScience)
                .build();

        //Relacionar objetos
        miAcademia.agregarCurso(cursoJava);
        miAcademia.agregarCurso(cursoDiseno);
        miAcademia.agregarCurso(cursoDataScience);


        // Asociar los instructores con la academia
        instructor1.setAcademia(miAcademia);
        instructor2.setAcademia(miAcademia);
        instructor3.setAcademia(miAcademia);


        //Guardar Instructor una sola vez
        academiaDAO.guardarInstructor(instructor1);
        academiaDAO.guardarInstructor(instructor2);
        academiaDAO.guardarInstructor(instructor3);

        estudiante1.getInscripciones().add(inscripcion1);
        estudiante2.getInscripciones().add(inscripcion2);
        estudiante3.getInscripciones().add(inscripcion3);





        /*
        miAcademia.asignarInstructor(instructor1);


        miAcademia.asignarInstructor(instructor2);


        miAcademia.asignarInstructor(instructor3);


        academiaDAO.guardarInstructor(instructor1);
        academiaDAO.guardarInstructor(instructor2);
        academiaDAO.guardarInstructor(instructor3);
        */


        //Lamar a los métodos obligatorios
        Curso cursoEncontrado = miAcademia.buscarCursoPorNombre("Java Avanzado");

        if (cursoEncontrado != null){
            // Si el curso se encontró, podemos usarlo de forma segura
            System.out.println("Nombre del curso: "+cursoEncontrado.getNombre());
        }else {
            //Si el curso no se encontró, muestra un mensaje de error
            System.out.println("Error: No se encontró el curso con ese nombre.");
        }

        inscripcion1.registrar();

        //Persistencia con JDBC


        //Recuperar y mostrar instructores de la academia
        System.out.println("\nInstructores de la academia con ID" + miAcademia.getId() + ":");
        List<Instructor> instructoresRecuperados = academiaDAO.obtenerInstructoresPorAcademia(miAcademia.getId());
        instructoresRecuperados.forEach(System.out::println);

    }
}