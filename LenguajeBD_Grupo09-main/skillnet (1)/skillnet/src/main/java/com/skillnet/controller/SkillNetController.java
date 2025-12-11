package com.skillnet.controller;

import com.skillnet.repository.SkillNetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/skillnet")
@CrossOrigin(origins = "*")
public class SkillNetController {
    
    @Autowired
    private SkillNetRepository skillNetRepository;
    
    // ==================== PROCEDIMIENTOS ====================
    
    @GetMapping("/procedimientos/cursos-por-categoria/{categoriaId}")
    public ResponseEntity<List<String>> getCursosPorCategoria(@PathVariable Long categoriaId) {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerCursosPorCategoria(categoriaId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/procedimientos/estudiantes-por-curso/{cursoId}")
    public ResponseEntity<List<Map<String, Object>>> getEstudiantesPorCurso(@PathVariable Long cursoId) {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerEstudiantesPorCurso(cursoId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/procedimientos/contar-cursos")
    public ResponseEntity<Integer> contarCursosActivos() {
        try {
            return ResponseEntity.ok(skillNetRepository.contarCursosActivos());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(0);
        }
    }
    
    @DeleteMapping("/procedimientos/eliminar-inscripciones-inactivas")
    public ResponseEntity<String> eliminarInscripcionesInactivas() {
        try {
            skillNetRepository.eliminarInscripcionesInactivas();
            return ResponseEntity.ok("Inscripciones inactivas eliminadas");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @PutMapping("/procedimientos/finalizar-inscripcion/{inscripcionId}")
    public ResponseEntity<String> finalizarInscripcion(@PathVariable Long inscripcionId) {
        try {
            skillNetRepository.finalizarInscripcion(inscripcionId);
            return ResponseEntity.ok("Inscripción finalizada");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @PostMapping("/procedimientos/registrar-calificacion")
    public ResponseEntity<String> registrarCalificacion(
            @RequestParam Long inscripcionId,
            @RequestParam Long evaluacionId,
            @RequestParam Double puntuacion) {
        try {
            skillNetRepository.registrarCalificacionSegura(inscripcionId, evaluacionId, puntuacion);
            return ResponseEntity.ok("Calificación registrada");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @PatchMapping("/procedimientos/actualizar-telefono")
    public ResponseEntity<String> actualizarTelefono(
            @RequestParam Long estudianteId,
            @RequestParam String telefono) {
        try {
            skillNetRepository.actualizarTelefonoEstudiante(estudianteId, telefono);
            return ResponseEntity.ok("Teléfono actualizado");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @GetMapping("/procedimientos/cursos-largos")
    public ResponseEntity<List<String>> getCursosLargos(@RequestParam String texto) {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerCursosLargos(texto));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/procedimientos/certificaciones-hoy")
    public ResponseEntity<List<String>> getCertificacionesHoy() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerCertificacionesHoy());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @PostMapping("/procedimientos/comentar-curso")
    public ResponseEntity<String> comentarCurso(
            @RequestParam Long cursoId,
            @RequestParam Long estudianteId,
            @RequestParam String comentario) {
        try {
            skillNetRepository.comentarCurso(cursoId, estudianteId, comentario);
            return ResponseEntity.ok("Comentario agregado");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @GetMapping("/procedimientos/promedio-curso/{cursoId}")
    public ResponseEntity<Double> getPromedioCurso(@PathVariable Long cursoId) {
        try {
            return ResponseEntity.ok(skillNetRepository.calcularPromedioCurso(cursoId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(0.0);
        }
    }
    
    @GetMapping("/procedimientos/estudiantes-sin-certificacion")
    public ResponseEntity<List<String>> getEstudiantesSinCertificacion() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerEstudiantesSinCertificacion());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @DeleteMapping("/procedimientos/eliminar-calificaciones/{inscripcionId}")
    public ResponseEntity<String> eliminarCalificaciones(@PathVariable Long inscripcionId) {
        try {
            skillNetRepository.eliminarCalificacionesInscripcion(inscripcionId);
            return ResponseEntity.ok("Calificaciones eliminadas");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    // ==================== VISTAS ====================
    
    @GetMapping("/vistas/cursos-detalle")
    public ResponseEntity<List<Map<String, Object>>> getCursosDetalle() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerCursosDetalle());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/vistas/estudiantes-inscritos")
    public ResponseEntity<List<Map<String, Object>>> getEstudiantesInscritos() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerEstudiantesInscritos());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/vistas/calificaciones-curso")
    public ResponseEntity<List<Map<String, Object>>> getCalificacionesPorCurso() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerCalificacionesPorCurso());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/vistas/certificaciones")
    public ResponseEntity<List<Map<String, Object>>> getCertificaciones() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerCertificaciones());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/vistas/comentarios-curso")
    public ResponseEntity<List<Map<String, Object>>> getComentariosPorCurso() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerComentariosPorCurso());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    // ==================== FUNCIONES ====================
    
    @GetMapping("/funciones/total-cursos")
    public ResponseEntity<Integer> getTotalCursos() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerTotalCursos());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(0);
        }
    }
    
    @GetMapping("/funciones/nombre-completo/{estudianteId}")
    public ResponseEntity<String> getNombreCompleto(@PathVariable Long estudianteId) {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerNombreCompletoEstudiante(estudianteId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
    
    @GetMapping("/funciones/promedio-estudiante/{estudianteId}")
    public ResponseEntity<Double> getPromedioEstudiante(@PathVariable Long estudianteId) {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerPromedioEstudiante(estudianteId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(0.0);
        }
    }
    
    @GetMapping("/funciones/inscripciones-activas")
    public ResponseEntity<Integer> getInscripcionesActivas() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerInscripcionesActivas());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(0);
        }
    }
    
    @GetMapping("/funciones/comentarios-curso/{cursoId}")
    public ResponseEntity<Integer> getComentariosCurso(@PathVariable Long cursoId) {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerComentariosCurso(cursoId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(0);
        }
    }
    
    // ==================== CURSORES ====================
    
    @GetMapping("/cursores/cursos")
    public ResponseEntity<List<String>> getCursosConCursor() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerCursosConCursor());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/cursores/estudiantes")
    public ResponseEntity<List<Map<String, Object>>> getEstudiantesConCursor() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerEstudiantesConCursor());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/cursores/instructores")
    public ResponseEntity<List<String>> getInstructoresConCursor() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerInstructoresConCursor());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/cursores/evaluaciones")
    public ResponseEntity<List<Map<String, Object>>> getEvaluacionesConCursor() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerEvaluacionesConCursor());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/cursores/certificaciones")
    public ResponseEntity<List<String>> getCertificacionesConCursor() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerCertificacionesConCursor());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/cursores/inscripciones")
    public ResponseEntity<List<Map<String, Object>>> getInscripcionesConCursor() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerInscripcionesConCursor());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    @GetMapping("/cursores/comentarios")
    public ResponseEntity<List<String>> getComentariosConCursor() {
        try {
            return ResponseEntity.ok(skillNetRepository.obtenerComentariosConCursor());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}