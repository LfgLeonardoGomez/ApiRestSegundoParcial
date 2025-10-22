package com.example.APIRestCursos.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.APIRestCursos.Dto.cursoDto.CursoCreate;
import com.example.APIRestCursos.Dto.cursoDto.CursoDto;
import com.example.APIRestCursos.Dto.cursoDto.CursoDtoMostrar;
import com.example.APIRestCursos.Dto.cursoDto.CursoEdit;
import com.example.APIRestCursos.Dto.cursoDto.CursoMapper;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteDto;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteDtoMostrar;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteMapper;
import com.example.APIRestCursos.entities.Curso;
import com.example.APIRestCursos.entities.Estudiante;
import com.example.APIRestCursos.entities.Profesor;
import com.example.APIRestCursos.repositories.CursoRepository;
import com.example.APIRestCursos.repositories.EstudianteRepository;
import com.example.APIRestCursos.repositories.ProfesorRepository;

@Service
public class CursoServiceImp implements CursoService{

    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private EstudianteRepository estudianteRepository;
    @Autowired
    private ProfesorRepository profesorRepository;

    @Override
    public CursoDto save(CursoCreate dto) {
        Curso curso = CursoMapper.toEntity(dto);
        curso = cursoRepository.save(curso);
        CursoDto cursoDto = CursoMapper.toDto(curso);
        return cursoDto;
    }

    @Override
    public CursoDto edit(Long id, CursoEdit cursoEdit) {
        Curso curso = cursoRepository.findById(id).orElseThrow(()->new NullPointerException("No se encontro el id buscado"));
        curso.setNombre(cursoEdit.getNombre());
        curso.setProfesor(cursoEdit.getProfesor());
        curso.setEstudiantes(cursoEdit.getEstudiantes());
        cursoRepository.save(curso);

        CursoDto cursoDto = CursoMapper.toDto(curso);
        return cursoDto;
    }

    @Override
    public CursoDtoMostrar buscaId(Long id) {
        Curso curso = cursoRepository.findById(id).orElseThrow(()-> new NullPointerException("No se encontro el ID buscado"));
        return CursoMapper.toDtoMostrar(curso);
        
        
    }

    @Override
    public Set<CursoDtoMostrar> traerTodos() {
        List<Curso> cursos = cursoRepository.findAll();
        Set<CursoDtoMostrar> cursosDto = cursos.stream()
        .map(CursoMapper::toDtoMostrar)
        .collect(Collectors.toSet());
        return cursosDto;
    }

    @Override
    public void eliminar(Long id) {
      
        Curso curso = cursoRepository.findById(id)
            .orElseThrow(()->new NullPointerException("Nose se encontro el id buscado"));
        curso.setEliminado(true);
        cursoRepository.save(curso);
        }

    @Override
    public void agregarEstudiante(Long cursoId, Long estudianteId) {
        Curso curso = cursoRepository.findById(cursoId)
            .orElseThrow(()->new NullPointerException("No se encontro el curso buscado"));
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
            .orElseThrow(()->new NullPointerException("No se encontro el alumno buscado"));
        curso.getEstudiantes().add(estudiante);
        estudiante.getCursos().add(curso);
        cursoRepository.save(curso);
    }

    @Override
    public Set<EstudianteDtoMostrar> mostrarEstudiantes(Long id) {
        Curso curso = cursoRepository.findById(id)
            .orElseThrow(()->new NullPointerException("No se encontro el curso buscado"));
        return curso.getEstudiantes().stream()
                .map(EstudianteMapper::toDtoMostrar)
                .collect(Collectors.toSet());
            }

    @Override
    public void agregarProfesor(Long cursoId, Long profesorId) {
       Curso curso = cursoRepository.findById(cursoId)
            .orElseThrow(()->new NullPointerException("No se encontro el curso buscado"));
        Profesor profesor = profesorRepository.findById(profesorId)
            .orElseThrow(()->new NullPointerException("No se encontro el alumno buscado"));

            curso.setProfesor(profesor);
            cursoRepository.save(curso);
    }

    

}
