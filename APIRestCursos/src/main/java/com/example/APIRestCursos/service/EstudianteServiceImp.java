package com.example.APIRestCursos.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.APIRestCursos.Dto.cursoDto.CursoDtoMostrar;
import com.example.APIRestCursos.Dto.cursoDto.CursoMapper;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteCreate;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteDto;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteEdit;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteMapper;
import com.example.APIRestCursos.entities.Curso;
import com.example.APIRestCursos.entities.Estudiante;
import com.example.APIRestCursos.repositories.EstudianteRepository;

@Service
public class EstudianteServiceImp implements EstudianteService{

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Override
    public EstudianteDto save(EstudianteCreate dto) {
       Estudiante estudiante = EstudianteMapper.toEntity(dto);
       estudiante = estudianteRepository.save(estudiante);
       return EstudianteMapper.toDto(estudiante);
       
    }

    @Override
    public EstudianteDto edit(Long id, EstudianteEdit dto) {
        Estudiante estudiante = estudianteRepository.findById(id).orElseThrow(()-> new NullPointerException("No se encontro el id buscado"));
        estudiante.setNombre(dto.getNombre());
        estudiante.setMatricula(dto.getMatricula());
        estudiante.setCursos(dto.getCursos());

        return EstudianteMapper.toDto(estudiante);
         
    }

    @Override
    public EstudianteDto buscaId(Long id) {
       Estudiante estudiante = estudianteRepository.findById(id)
       .orElseThrow(()->new NullPointerException("estudiante no encontrado para el id"));
       
       return EstudianteMapper.toDto(estudiante);
    }

    @Override
    public Set<EstudianteDto> traerTodos() {
       return estudianteRepository.findAllByEliminadoFalse().stream()
       .map(EstudianteMapper::toDto)
       .collect(Collectors.toSet())
       ;
    }

    @Override
    public void eliminar(Long id) {
        Estudiante estudiante = estudianteRepository.findById(id)
            .orElseThrow(()->new NullPointerException("Nose se encontro el id buscado"));
        estudiante.setEliminado(true);
        estudianteRepository.save(estudiante);
        }

    @Override
    public Set<CursoDtoMostrar> mostrarCursos(Long id) {

         Estudiante estudiante = estudianteRepository.findById(id)
            .orElseThrow(()->new NullPointerException("No se encontro el curso buscado"));
        return estudiante.getCursos().stream()
                .map(CursoMapper::toDtoMostrar)
                .collect(Collectors.toSet());
            }

    }


