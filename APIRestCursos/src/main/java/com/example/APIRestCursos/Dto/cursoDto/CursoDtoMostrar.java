package com.example.APIRestCursos.Dto.cursoDto;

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
public class CursoDtoMostrar {
  private Long id;
    private String nombre;
    private Profesor profesor;
}
