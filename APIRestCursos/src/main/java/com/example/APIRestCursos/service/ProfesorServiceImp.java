package com.example.APIRestCursos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.APIRestCursos.Dto.profesorDto.ProfesorCreate;
import com.example.APIRestCursos.Dto.profesorDto.ProfesorDto;
import com.example.APIRestCursos.Dto.profesorDto.ProfesorEdit;
import com.example.APIRestCursos.Dto.profesorDto.ProfesorMapper;
import com.example.APIRestCursos.entities.Profesor;
import com.example.APIRestCursos.repositories.ProfesorRepository;

@Service
public class ProfesorServiceImp implements ProfesorService{

    @Autowired
    ProfesorRepository profesorRepository;
    @Override
    public ProfesorDto save(ProfesorCreate dto) {
        Profesor profesor = ProfesorMapper.toEntity(dto);
        profesorRepository.save(profesor);
        return ProfesorMapper.toDto(profesor);

    }

    @Override
    public ProfesorDto edit(Long id, ProfesorEdit dto) {
        Profesor profesor = profesorRepository.findById(id)
            .orElseThrow(()->new NullPointerException("No se encontro el ID buscado."));
        profesor.setNombre(dto.getNombre());
        profesor.setEmail(dto.getEmail());
        profesorRepository.save(profesor);
        return ProfesorMapper.toDto(profesor);
    }

    @Override
    public ProfesorDto buscaId(Long id) {
        Profesor profesor = profesorRepository.findById(id)
            .orElseThrow(()->new NullPointerException("No se encontro el ID buscado."));
        return ProfesorMapper.toDto(profesor);

    }

    @Override
    public List<ProfesorDto> traerTodos() {
        return profesorRepository.findAll().stream()
        .map(ProfesorMapper::toDto)
        .toList();
    }

    @Override
    public void eliminar(Long id) {
        Profesor profesor = profesorRepository.findById(id)
            .orElseThrow(()->new NullPointerException("No se encontro el id buscado"));
        profesor.setEliminado(true);
        profesorRepository.save(profesor);

    }

}
