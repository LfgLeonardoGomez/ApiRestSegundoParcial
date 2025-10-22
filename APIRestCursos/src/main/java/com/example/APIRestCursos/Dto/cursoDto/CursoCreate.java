package com.example.APIRestCursos.Dto.cursoDto;

import java.util.ArrayList;

import com.example.APIRestCursos.entities.Estudiante;
import com.example.APIRestCursos.entities.Profesor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class CursoCreate {

    private String nombre;
    
}
