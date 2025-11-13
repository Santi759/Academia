package com.academia.entidades;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Modulo {
    private int id;
    private String titulo;
    private String contenido;
}
