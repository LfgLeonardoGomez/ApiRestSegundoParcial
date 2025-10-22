package com.example.APIRestCursos.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.APIRestCursos.entities.Estudiante;
@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long>{
    List<Estudiante> findAllByEliminadoFalse();

}
