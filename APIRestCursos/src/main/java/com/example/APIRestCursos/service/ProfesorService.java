package com.example.APIRestCursos.service;

import java.util.List;

import com.example.APIRestCursos.Dto.profesorDto.ProfesorCreate;
import com.example.APIRestCursos.Dto.profesorDto.ProfesorDto;
import com.example.APIRestCursos.Dto.profesorDto.ProfesorEdit;



public interface ProfesorService {

     public ProfesorDto save(ProfesorCreate dto);
    public ProfesorDto edit(Long id, ProfesorEdit dto);
    public ProfesorDto buscaId(Long id);
    public List<ProfesorDto> traerTodos();
    public void eliminar(Long id);
}
