package com.example.APIRestCursos.Dto.cursoDto;

import com.example.APIRestCursos.Dto.estudianteDto.EstudianteDtoMostrar;
import com.example.APIRestCursos.entities.Curso;
import com.example.APIRestCursos.entities.Estudiante;

public class CursoMapper {

    public static Curso toEntity (CursoCreate dto){
        return new Curso().builder()
            .nombre(dto.getNombre())
            .build();
    }

    public static CursoDto toDto (Curso curso){
        return new CursoDto().builder()
            .id(curso.getId())
            .nombre(curso.getNombre())
            .profesor(curso.getProfesor())
            .estudiantes(curso.getEstudiantes())
            .build();
    }
     public static CursoDtoMostrar toDtoMostrar(Curso curso){
        return new CursoDtoMostrar().builder()
            .id(curso.getId())
            .nombre(curso.getNombre())
            .build();
    }

}
