package com.example.APIRestCursos.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.APIRestCursos.entities.Curso;
import com.example.APIRestCursos.entities.Estudiante;
@Repository
public interface CursoRepository extends JpaRepository<Curso,Long>{
        List<Estudiante> findAllByEliminadoFalse();

}
