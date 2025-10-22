package com.example.APIRestCursos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.APIRestCursos.Dto.estudianteDto.EstudianteCreate;
import com.example.APIRestCursos.Dto.estudianteDto.EstudianteEdit;
import com.example.APIRestCursos.service.EstudianteService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@CrossOrigin("*")
@RequestMapping("/estudiante")
public class EstudianteController {

    @Autowired
    EstudianteService estudianteService;

    @PostMapping("")
    public ResponseEntity crear(@RequestBody EstudianteCreate dto) {
        try {
            return ResponseEntity.ok().body(estudianteService.save(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("no se pudo crear el estudiante correctamente: "+ e.getMessage());
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity actualizar(@PathVariable Long id, @RequestBody EstudianteEdit dto) {
        try {
            return ResponseEntity.ok().body(estudianteService.edit(id,dto));
        } catch (Exception e) {
            return ResponseEntity.ok().body("No se pudo actualizar el estudiante" + e.getMessage());
        }
    }

    @GetMapping("")
    public ResponseEntity<?> traerTodos() {
        try {
            return ResponseEntity.ok().body(estudianteService.traerTodos());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ocurrio un problema: " + e.getMessage());
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity buscarID(@PathVariable Long id) {
        try {
            return ResponseEntity.ok().body(estudianteService.buscaId(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("No se encontro el id ingresado: " + e.getMessage());
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity eliminar(@PathVariable Long id) {
        try {
            estudianteService.eliminar(id);
            return ResponseEntity.ok().body("estudiante eliminado correctamente...");
        } catch (Exception e) {
            return ResponseEntity.ok().body("Ocurrio un problema: " + e.getMessage());
        }
    }
    @GetMapping("/{id}/mostrarCursos")
    public ResponseEntity mostrarCursos(@PathVariable Long id) {
        try {
            return ResponseEntity.ok().body(estudianteService.mostrarCursos(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("no se pudo mostrar los estudiantes: " + e.getMessage());
        }
    }
    
    
    

}
