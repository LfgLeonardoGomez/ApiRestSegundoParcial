package com.example.APIRestCursos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.APIRestCursos.Dto.profesorDto.ProfesorCreate;
import com.example.APIRestCursos.Dto.profesorDto.ProfesorEdit;
import com.example.APIRestCursos.service.ProfesorService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;




@RestController
@CrossOrigin("*")
@RequestMapping("/profesor")
public class ProfesorController {

        @Autowired
        ProfesorService profesorService;

    @PostMapping("")
    public ResponseEntity crear(@RequestBody ProfesorCreate dto) {
        try {
            return ResponseEntity.ok().body(profesorService.save(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("No se pudo crear el profesor: " + e.getMessage());
        }
        
    }

    @PutMapping("/{id}")
    public ResponseEntity edit(@PathVariable Long id, @RequestBody ProfesorEdit dto) {
       try {
            return ResponseEntity.ok().body(profesorService.edit(id, dto));
       } catch (Exception e) {
            return ResponseEntity.badRequest().body("error al modificar el profesor: " + e.getMessage());
       }
    }

    @GetMapping("")
    public ResponseEntity traerTodos() {
        try {
            return ResponseEntity.ok().body(profesorService.traerTodos());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ocurrio un problema: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity buscarId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok().body(profesorService.buscaId(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("ocurrio un problema: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity eliminar(@PathVariable Long id){
        try {
            profesorService.eliminar(id);
            return ResponseEntity.ok().body("profesor eliminado correctamente...");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("no se pudo eliminar...");
        }
    }
    
    
}
