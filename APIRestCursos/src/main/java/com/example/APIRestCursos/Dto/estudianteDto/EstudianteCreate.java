package com.example.APIRestCursos.Dto.estudianteDto;

import java.util.List;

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
@ToString
public class EstudianteCreate {

    private String nombre;
    private Long matricula;
}
