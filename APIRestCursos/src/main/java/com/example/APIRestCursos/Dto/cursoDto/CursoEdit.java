package com.example.APIRestCursos.Dto.cursoDto;

import java.util.ArrayList;
import java.util.Set;

import com.example.APIRestCursos.entities.Estudiante;
import com.example.APIRestCursos.entities.Profesor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CursoEdit {

    private String nombre;
    private Profesor profesor;
    private Set<Estudiante> estudiantes;
}
