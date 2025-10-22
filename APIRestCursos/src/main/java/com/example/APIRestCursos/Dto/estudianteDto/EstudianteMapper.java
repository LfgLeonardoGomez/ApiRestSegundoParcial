package com.example.APIRestCursos.Dto.estudianteDto;

import com.example.APIRestCursos.entities.Estudiante;

public class EstudianteMapper {

    public static EstudianteDto toDto(Estudiante estudiante){
        EstudianteDto estudianteDto = new EstudianteDto().builder()
            .id(estudiante.getId())
            .nombre(estudiante.getNombre())
            .matricula(estudiante.getMatricula())
            .cursos(estudiante.getCursos())
            .build();
            return estudianteDto;
    }

    public static Estudiante toEntity(EstudianteCreate dto){
        return new Estudiante().builder()
            .nombre(dto.getNombre())
            .matricula(dto.getMatricula())
            .build();
    }
    public static EstudianteDtoMostrar toDtoMostrar(Estudiante estudiante){
        return new EstudianteDtoMostrar().builder()
            .id(estudiante.getId())
            .nombre(estudiante.getNombre())
            .matricula(estudiante.getMatricula())
            .build();
    }

}
