package com.example.APIRestCursos.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.APIRestCursos.entities.Profesor;
@Repository
public interface ProfesorRepository extends JpaRepository<Profesor, Long>{
    List<Profesor> findAllByEliminadoFalse();

}
