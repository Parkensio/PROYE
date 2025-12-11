package com.skillnet.controller;

import com.skillnet.entity.Inscripcion;
import com.skillnet.repository.InscripcionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inscripciones")
@CrossOrigin(origins = "*")
public class InscripcionController {
    
    @Autowired
    private InscripcionRepository inscripcionRepository;
    
    // CREATE
    @PostMapping
    public ResponseEntity<String> crearInscripcion(@RequestBody Inscripcion inscripcion) {
        try {
            inscripcionRepository.insertarInscripcion(inscripcion);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body("Inscripción creada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al crear inscripción: " + e.getMessage());
        }
    }
    
    // READ ALL
    @GetMapping
    public ResponseEntity<List<Inscripcion>> obtenerTodasLasInscripciones() {
        try {
            List<Inscripcion> inscripciones = inscripcionRepository.obtenerInscripciones();
            return ResponseEntity.ok(inscripciones);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Inscripcion> obtenerInscripcionPorId(@PathVariable Long id) {
        try {
            Inscripcion inscripcion = inscripcionRepository.obtenerInscripcionPorId(id);
            return ResponseEntity.ok(inscripcion);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
    
    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarInscripcion(
            @PathVariable Long id, 
            @RequestBody Inscripcion inscripcion) {
        try {
            inscripcion.setInscripcionId(id);
            inscripcionRepository.actualizarInscripcion(inscripcion);
            return ResponseEntity.ok("Inscripción actualizada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al actualizar inscripción: " + e.getMessage());
        }
    }
    
    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarInscripcion(@PathVariable Long id) {
        try {
            inscripcionRepository.eliminarInscripcion(id);
            return ResponseEntity.ok("Inscripción eliminada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al eliminar inscripción: " + e.getMessage());
        }
    }
    
    // Finalizar inscripción
    @PutMapping("/{id}/finalizar")
    public ResponseEntity<String> finalizarInscripcion(@PathVariable Long id) {
        try {
            inscripcionRepository.finalizarInscripcion(id);
            return ResponseEntity.ok("Inscripción finalizada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al finalizar inscripción: " + e.getMessage());
        }
    }
    
    // Inscripciones activas
    @GetMapping("/activas/cantidad")
    public ResponseEntity<Integer> obtenerInscripcionesActivas() {
        try {
            Integer cantidad = inscripcionRepository.obtenerInscripcionesActivas();
            return ResponseEntity.ok(cantidad);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(0);
        }
    }
}