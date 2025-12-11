package com.skillnet.controller;

import com.skillnet.entity.Calificacion;
import com.skillnet.repository.CalificacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/calificaciones")
@CrossOrigin(origins = "*")
public class CalificacionController {
    
    @Autowired
    private CalificacionRepository calificacionRepository;
    
    @PostMapping
    public ResponseEntity<String> crearCalificacion(@RequestBody Calificacion calificacion) {
        try {
            calificacionRepository.insertarCalificacion(calificacion);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body("Calificación creada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Calificacion>> obtenerTodasLasCalificaciones() {
        try {
            return ResponseEntity.ok(calificacionRepository.obtenerCalificaciones());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Calificacion> obtenerCalificacionPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(calificacionRepository.obtenerCalificacionPorId(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarCalificacion(
            @PathVariable Long id, @RequestBody Calificacion calificacion) {
        try {
            calificacion.setCalificacionId(id);
            calificacionRepository.actualizarCalificacion(calificacion);
            return ResponseEntity.ok("Calificación actualizada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarCalificacion(@PathVariable Long id) {
        try {
            calificacionRepository.eliminarCalificacion(id);
            return ResponseEntity.ok("Calificación eliminada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @PostMapping("/registrar-segura")
    public ResponseEntity<String> registrarCalificacionSegura(
            @RequestParam Long inscripcionId,
            @RequestParam Long evaluacionId,
            @RequestParam Double puntuacion) {
        try {
            calificacionRepository.registrarCalificacionSegura(inscripcionId, evaluacionId, puntuacion);
            return ResponseEntity.ok("Calificación registrada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @DeleteMapping("/inscripcion/{inscripcionId}")
    public ResponseEntity<String> eliminarCalificacionesPorInscripcion(@PathVariable Long inscripcionId) {
        try {
            calificacionRepository.eliminarCalificacionesInscripcion(inscripcionId);
            return ResponseEntity.ok("Calificaciones eliminadas exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
}