package com.skillnet.controller;

import com.skillnet.entity.Curso;
import com.skillnet.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin(origins = "*")
public class CursoController {
    
    @Autowired
    private CursoRepository cursoRepository;
    
    // CREATE
    @PostMapping
    public ResponseEntity<String> crearCurso(@RequestBody Curso curso) {
        try {
            cursoRepository.insertarCurso(curso);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body("Curso creado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al crear curso: " + e.getMessage());
        }
    }
    
    // READ ALL
    @GetMapping
    public ResponseEntity<List<Curso>> obtenerTodosLosCursos() {
        try {
            List<Curso> cursos = cursoRepository.obtenerCursos();
            return ResponseEntity.ok(cursos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtenerCursoPorId(@PathVariable Long id) {
        try {
            Curso curso = cursoRepository.obtenerCursoPorId(id);
            return ResponseEntity.ok(curso);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
    
    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<String> actualizarCurso(
            @PathVariable Long id, 
            @RequestBody Curso curso) {
        try {
            curso.setCursoId(id);
            cursoRepository.actualizarCurso(curso);
            return ResponseEntity.ok("Curso actualizado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al actualizar curso: " + e.getMessage());
        }
    }
    
    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarCurso(@PathVariable Long id) {
        try {
            cursoRepository.eliminarCurso(id);
            return ResponseEntity.ok("Curso eliminado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al eliminar curso: " + e.getMessage());
        }
    }
    
    // Cursos por categoría
    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<List<String>> obtenerCursosPorCategoria(@PathVariable Long categoriaId) {
        try {
            List<String> cursos = cursoRepository.obtenerCursosPorCategoria(categoriaId);
            return ResponseEntity.ok(cursos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    // Total de cursos
    @GetMapping("/total")
    public ResponseEntity<Integer> obtenerTotalCursos() {
        try {
            Integer total = cursoRepository.contarCursos();
            return ResponseEntity.ok(total);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(0);
        }
    }
    
    // Cursos largos
    @GetMapping("/largos")
    public ResponseEntity<List<String>> obtenerCursosLargos(@RequestParam String duracion) {
        try {
            List<String> cursos = cursoRepository.obtenerCursosLargos(duracion);
            return ResponseEntity.ok(cursos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    // Promedio del curso
    @GetMapping("/{id}/promedio")
    public ResponseEntity<Double> obtenerPromedioCurso(@PathVariable Long id) {
        try {
            Double promedio = cursoRepository.obtenerPromedioCurso(id);
            return ResponseEntity.ok(promedio);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(0.0);
        }
    }
    
    // Comentarios del curso
    @GetMapping("/{id}/comentarios/cantidad")
    public ResponseEntity<Integer> obtenerComentariosCurso(@PathVariable Long id) {
        try {
            Integer cantidad = cursoRepository.obtenerComentariosCurso(id);
            return ResponseEntity.ok(cantidad);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(0);
        }
    }
    
    // Vista: Cursos con detalle
    @GetMapping("/detalle")
    public ResponseEntity<List<Map<String, Object>>> obtenerCursosDetalle() {
        try {
            List<Map<String, Object>> cursos = cursoRepository.obtenerCursosDetalle();
            return ResponseEntity.ok(cursos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}