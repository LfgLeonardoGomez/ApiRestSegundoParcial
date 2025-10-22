package com.example.APIRestCursos.service;

import java.util.List;
import java.util.Set;

import com.example.APIRestCursos.Dto.cursoDto.CursoDtoMostrar;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteCreate;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteDto;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteDtoMostrar;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteEdit;



public interface EstudianteService{

    public EstudianteDto save(EstudianteCreate dto);
    public EstudianteDto edit(Long id, EstudianteEdit dto);
    public EstudianteDto buscaId(Long id);
    public Set<EstudianteDto> traerTodos();
    public void eliminar(Long id);
    public Set<CursoDtoMostrar> mostrarCursos(Long id);


}
