package com.example.APIRestCursos.Dto.cursoDto;

import java.util.List;
import java.util.Set;

import com.example.APIRestCursos.entities.Estudiante;
import com.example.APIRestCursos.entities.Profesor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class CursoDto {

    private Long id;
    private String nombre;
    private Profesor profesor;
    private Set<Estudiante> estudiantes;

}
