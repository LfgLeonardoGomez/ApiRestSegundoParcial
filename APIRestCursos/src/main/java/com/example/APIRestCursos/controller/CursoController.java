package com.example.APIRestCursos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.APIRestCursos.Dto.cursoDto.CursoCreate;
import com.example.APIRestCursos.Dto.cursoDto.CursoEdit;
import com.example.APIRestCursos.repositories.CursoRepository;
import com.example.APIRestCursos.service.CursoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@CrossOrigin("*")
@RequestMapping("/curso")
public class CursoController {

    @Autowired
    CursoService cursoService;

    @PostMapping("")
    public ResponseEntity crear(@RequestBody CursoCreate curso) {
        try {
            return ResponseEntity.ok().body(cursoService.save(curso));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ocurrio un error al guardar el curso: " + e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity actualizar(@PathVariable Long id, @RequestBody CursoEdit curso) {
        try {
            return ResponseEntity.ok().body(cursoService.edit(id, curso));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ocurrio un error: "+ e.getMessage());
        }        
    }

    @GetMapping("")
    public ResponseEntity traerTodos() {
        try {
            return ResponseEntity.ok().body(cursoService.traerTodos());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ocuririo un error : " + e.getMessage());
        }
        
    }

    @GetMapping("/{id}")
    public ResponseEntity buscarId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok().body(cursoService.buscaId(id));
        } catch (Exception e) {
            return ResponseEntity.ok().body("Ocurrio un error : " + e.getMessage());
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity eliminar(@PathVariable Long id){
        try {
            cursoService.eliminar(id);
            return ResponseEntity.ok().body("curso eliminado correctamente...");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("ocurrio un problema: " + e.getMessage());
        }
    }

    @PostMapping("/{cursoId}/agregarAlumno/{alumnoId}")
    public ResponseEntity agregarAlumno(@PathVariable Long cursoId, @PathVariable Long alumnoId) {
        
        try {
            cursoService.agregarEstudiante(cursoId, alumnoId);
            return ResponseEntity.ok().body("Alumno agregado correctamente al curso");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ocurrio un error: " + e.getMessage());
        }

    }
    @GetMapping("/{id}/mostrarEstudiantes")
    public ResponseEntity mostrarEstudiantes(@PathVariable Long id) {
        try {
            return ResponseEntity.ok().body(cursoService.mostrarEstudiantes(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("no se pudo mostrar los estudiantes: " + e.getMessage());
        }
    }
    @PostMapping("/{cursoId}/agregarProfesor/{profesorId}")
    public ResponseEntity agregarProfesor(@PathVariable Long cursoId, @PathVariable Long profesorId) {
        
        try {
            cursoService.agregarProfesor(cursoId, profesorId);
            return ResponseEntity.ok().body("profesor agregado correctamente al curso");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ocurrio un error: " + e.getMessage());
        }

    }
    
    
}
