package com.skillnet.controller;

import com.skillnet.entity.Certificacion;
import com.skillnet.repository.CertificacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/certificaciones")
@CrossOrigin(origins = "*")
public class CertificacionController {
    
    @Autowired
    private CertificacionRepository certificacionRepository;
    
    @PostMapping
    public ResponseEntity<String> crearCertificacion(@RequestBody Certificacion certificacion) {
        try {
            certificacionRepository.insertarCertificacion(certificacion);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body("Certificación creada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Certificacion>> obtenerTodasLasCertificaciones() {
        try {
            return ResponseEntity.ok(certificacionRepository.obtenerCertificaciones());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Certificacion> obtenerCertificacionPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(certificacionRepository.obtenerCertificacionPorId(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarCertificacion(
            @PathVariable Long id, @RequestBody Certificacion certificacion) {
        try {
            certificacion.setCertificacionId(id);
            certificacionRepository.actualizarCertificacion(certificacion);
            return ResponseEntity.ok("Certificación actualizada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarCertificacion(@PathVariable Long id) {
        try {
            certificacionRepository.eliminarCertificacion(id);
            return ResponseEntity.ok("Certificación eliminada exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @GetMapping("/hoy")
    public ResponseEntity<List<String>> obtenerCertificacionesHoy() {
        try {
            return ResponseEntity.ok(certificacionRepository.obtenerCertificacionesHoy());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}