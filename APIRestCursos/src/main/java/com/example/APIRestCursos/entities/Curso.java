package com.example.APIRestCursos.entities;


import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@ToString
public class Curso {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;

    @ManyToOne
    @JoinColumn( name = "profesor_id")
    private Profesor profesor;
    
    @Builder.Default
    private boolean eliminado = false;
    
    @ManyToMany
    @JoinTable( name = "Curso-estudiante",
        joinColumns = @JoinColumn ( name = "curso_id"),
        inverseJoinColumns = @JoinColumn( name = "estudiante_id")
    )
    private Set<Estudiante> estudiantes = new HashSet<>();
}
