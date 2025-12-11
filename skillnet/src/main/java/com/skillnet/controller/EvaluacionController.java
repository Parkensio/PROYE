package com.skillnet.controller;

import com.skillnet.entity.Evaluacion;
import com.skillnet.repository.EvaluacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/evaluaciones")
@CrossOrigin(origins = "*")
public class EvaluacionController {
    
    @Autowired
    private EvaluacionRepository evaluacionRepository;
    
    @PostMapping
    public ResponseEntity<String> crearEvaluacion(@RequestBody Evaluacion evaluacion) {
        try {
            evaluacionRepository.insertarEvaluacion(evaluacion);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body("Evaluación creada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Evaluacion>> obtenerTodasLasEvaluaciones() {
        try {
            return ResponseEntity.ok(evaluacionRepository.obtenerEvaluaciones());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Evaluacion> obtenerEvaluacionPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(evaluacionRepository.obtenerEvaluacionPorId(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarEvaluacion(
            @PathVariable Long id, @RequestBody Evaluacion evaluacion) {
        try {
            evaluacion.setEvaluacionId(id);
            evaluacionRepository.actualizarEvaluacion(evaluacion);
            return ResponseEntity.ok("Evaluación actualizada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarEvaluacion(@PathVariable Long id) {
        try {
            evaluacionRepository.eliminarEvaluacion(id);
            return ResponseEntity.ok("Evaluación eliminada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
}