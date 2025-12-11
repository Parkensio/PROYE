package com.skillnet.controller;

import com.skillnet.entity.Estudiante;
import com.skillnet.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
@CrossOrigin(origins = "*")
public class EstudianteController {
    
    @Autowired
    private EstudianteService estudianteService;
    
    // CREATE
    @PostMapping
    public ResponseEntity<String> crearEstudiante(@RequestBody Estudiante estudiante) {
        try {
            estudianteService.crearEstudiante(estudiante);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body("Estudiante creado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al crear estudiante: " + e.getMessage());
        }
    }
    
    // READ ALL
    @GetMapping
    public ResponseEntity<List<Estudiante>> obtenerTodosLosEstudiantes() {
        try {
            List<Estudiante> estudiantes = estudianteService.obtenerTodosLosEstudiantes();
            return ResponseEntity.ok(estudiantes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtenerEstudiantePorId(@PathVariable Long id) {
        try {
            Estudiante estudiante = estudianteService.obtenerEstudiantePorId(id);
            return ResponseEntity.ok(estudiante);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
    
    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarEstudiante(
            @PathVariable Long id, 
            @RequestBody Estudiante estudiante) {
        try {
            estudiante.setEstudianteId(id);
            estudianteService.actualizarEstudiante(estudiante);
            return ResponseEntity.ok("Estudiante actualizado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al actualizar estudiante: " + e.getMessage());
        }
    }
    
    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarEstudiante(@PathVariable Long id) {
        try {
            estudianteService.eliminarEstudiante(id);
            return ResponseEntity.ok("Estudiante eliminado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al eliminar estudiante: " + e.getMessage());
        }
    }
    
    // Actualizar teléfono
    @PatchMapping("/{id}/telefono")
    public ResponseEntity<String> actualizarTelefono(
            @PathVariable Long id, 
            @RequestParam String telefono) {
        try {
            estudianteService.actualizarTelefono(id, telefono);
            return ResponseEntity.ok("Teléfono actualizado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al actualizar teléfono: " + e.getMessage());
        }
    }
    
    // Obtener nombre completo
    @GetMapping("/{id}/nombre-completo")
    public ResponseEntity<String> obtenerNombreCompleto(@PathVariable Long id) {
        try {
            String nombreCompleto = estudianteService.obtenerNombreCompleto(id);
            return ResponseEntity.ok(nombreCompleto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("No se encontró el estudiante");
        }
    }
    
    // Obtener promedio
    @GetMapping("/{id}/promedio")
    public ResponseEntity<Double> obtenerPromedioEstudiante(@PathVariable Long id) {
        try {
            Double promedio = estudianteService.obtenerPromedioEstudiante(id);
            return ResponseEntity.ok(promedio);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(0.0);
        }
    }
    
    // Estudiantes sin certificación
    @GetMapping("/sin-certificacion")
    public ResponseEntity<List<String>> obtenerEstudiantesSinCertificacion() {
        try {
            List<String> estudiantes = estudianteService.obtenerEstudiantesSinCertificacion();
            return ResponseEntity.ok(estudiantes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}