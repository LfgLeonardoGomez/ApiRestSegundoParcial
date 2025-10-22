package com.example.APIRestCursos.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.example.APIRestCursos.Dto.cursoDto.CursoCreate;
import com.example.APIRestCursos.Dto.cursoDto.CursoDto;
import com.example.APIRestCursos.Dto.cursoDto.CursoDtoMostrar;
import com.example.APIRestCursos.Dto.cursoDto.CursoEdit;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteDtoMostrar;

public interface CursoService {

    public CursoDto save(CursoCreate curso);
    public CursoDto edit(Long id, CursoEdit curso);
    public CursoDtoMostrar buscaId(Long id);
    public Set<CursoDtoMostrar> traerTodos();
    public void eliminar(Long id);
    public void agregarEstudiante(Long curdoId, Long estudianteId);
    public Set<EstudianteDtoMostrar> mostrarEstudiantes(Long id);
    public void agregarProfesor(Long cursoId, Long profesorId);
}
