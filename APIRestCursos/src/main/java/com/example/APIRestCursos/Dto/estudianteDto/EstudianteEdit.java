package com.example.APIRestCursos.Dto.estudianteDto;

import java.util.ArrayList;
import java.util.Set;

import com.example.APIRestCursos.entities.Curso;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteEdit {

    private String nombre;
    private Long matricula;
    private Set<Curso> cursos;
}
