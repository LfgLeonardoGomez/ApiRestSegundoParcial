package com.example.APIRestCursos.Dto.profesorDto;

import com.example.APIRestCursos.entities.Profesor;

public class ProfesorMapper {

    public static Profesor toEntity (ProfesorCreate dto){
        
        return new Profesor().builder()
            .nombre(dto.getNombre())
            .email(dto.getEmail())
            .build();
    }

    public static ProfesorDto toDto (Profesor profesor){

        return new ProfesorDto().builder()
            .id(profesor.getId())
            .nombre(profesor.getNombre())
            .email(profesor.getEmail())
            .build();
    }
}
