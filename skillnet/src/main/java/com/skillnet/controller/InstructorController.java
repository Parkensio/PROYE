package com.skillnet.controller;

import com.skillnet.entity.Instructor;
import com.skillnet.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/instructores")
@CrossOrigin(origins = "*")
public class InstructorController {
    
    @Autowired
    private InstructorRepository instructorRepository;
    
    // CREATE
    @PostMapping
    public ResponseEntity<String> crearInstructor(@RequestBody Instructor instructor) {
        try {
            instructorRepository.insertarInstructor(instructor);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body("Instructor creado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al crear instructor: " + e.getMessage());
        }
    }
    
    // READ ALL
    @GetMapping
    public ResponseEntity<List<Instructor>> obtenerTodosLosInstructores() {
        try {
            List<Instructor> instructores = instructorRepository.obtenerInstructores();
            return ResponseEntity.ok(instructores);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Instructor> obtenerInstructorPorId(@PathVariable Long id) {
        try {
            Instructor instructor = instructorRepository.obtenerInstructorPorId(id);
            return ResponseEntity.ok(instructor);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
    
    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarInstructor(
            @PathVariable Long id, 
            @RequestBody Instructor instructor) {
        try {
            instructor.setInstructorId(id);
            instructorRepository.actualizarInstructor(instructor);
            return ResponseEntity.ok("Instructor actualizado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al actualizar instructor: " + e.getMessage());
        }
    }
    
    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarInstructor(@PathVariable Long id) {
        try {
            instructorRepository.eliminarInstructor(id);
            return ResponseEntity.ok("Instructor eliminado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al eliminar instructor: " + e.getMessage());
        }
    }
}