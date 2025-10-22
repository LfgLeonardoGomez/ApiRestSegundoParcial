package com.example.APIRestCursos.Dto.estudianteDto;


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
public class EstudianteDtoMostrar {
    private Long id;
private String nombre;
    private Long matricula;
}
