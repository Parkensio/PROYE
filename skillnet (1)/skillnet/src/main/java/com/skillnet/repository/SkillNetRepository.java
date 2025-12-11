package com.skillnet.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class SkillNetRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    // ==================== PROCEDIMIENTOS ALMACENADOS ====================
    
    // 1. Cursos por categoría
    public List<String> obtenerCursosPorCategoria(Long categoriaId) {
        String sql = "SELECT nombre FROM Cursos WHERE categoria_id = ?";
        return jdbcTemplate.queryForList(sql, String.class, categoriaId);
    }
    
    // 2. Estudiantes por curso
    public List<Map<String, Object>> obtenerEstudiantesPorCurso(Long cursoId) {
        String sql = "SELECT est.nombre, est.apellido FROM Estudiantes est " +
                    "JOIN Inscripciones ins ON est.estudiante_id = ins.estudiante_id " +
                    "WHERE ins.curso_id = ?";
        return jdbcTemplate.queryForList(sql, cursoId);
    }
    
    // 3. Contar cursos activos
    public Integer contarCursosActivos() {
        String sql = "SELECT COUNT(*) FROM Cursos";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }
    
    // 4. Eliminar inscripciones inactivas
    public void eliminarInscripcionesInactivas() {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_eliminar_inscripciones_inactivas");
        jdbcCall.execute();
    }
    
    // 5. Finalizar inscripción
    public void finalizarInscripcion(Long inscripcionId) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_finalizar_inscripcion");
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", inscripcionId);
        jdbcCall.execute(params);
    }
    
    // 6. Registrar calificación segura
    public void registrarCalificacionSegura(Long inscripcionId, Long evaluacionId, Double puntuacion) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_registrar_calificacion_segura");
        Map<String, Object> params = new HashMap<>();
        params.put("p_inscripcion_id", inscripcionId);
        params.put("p_evaluacion_id", evaluacionId);
        params.put("p_puntuacion", puntuacion);
        jdbcCall.execute(params);
    }
    
    // 7. Actualizar teléfono de estudiante
    public void actualizarTelefonoEstudiante(Long estudianteId, String nuevoTelefono) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_actualizar_telefono");
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", estudianteId);
        params.put("p_nuevo_tel", nuevoTelefono);
        jdbcCall.execute(params);
    }
    
    // 8. Cursos largos
    public List<String> obtenerCursosLargos(String textoDuracion) {
        String sql = "SELECT nombre FROM Cursos WHERE duracion LIKE ?";
        return jdbcTemplate.queryForList(sql, String.class, "%" + textoDuracion + "%");
    }
    
    // 9. Certificaciones emitidas hoy
    public List<String> obtenerCertificacionesHoy() {
        String sql = "SELECT nombre_certificacion FROM Certificaciones " +
                    "WHERE TRUNC(fecha_emision) = TRUNC(SYSDATE)";
        return jdbcTemplate.queryForList(sql, String.class);
    }
    
    // 10. Comentar curso
    public void comentarCurso(Long cursoId, Long estudianteId, String comentario) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_comentar_curso");
        Map<String, Object> params = new HashMap<>();
        params.put("p_curso_id", cursoId);
        params.put("p_est_id", estudianteId);
        params.put("p_texto", comentario);
        jdbcCall.execute(params);
    }
    
    // 11. Calcular promedio de curso
    public Double calcularPromedioCurso(Long cursoId) {
        String sql = "SELECT AVG(c.puntuacion_obtenida) FROM Calificaciones c " +
                    "JOIN Evaluaciones e ON c.evaluacion_id = e.evaluacion_id " +
                    "WHERE e.curso_id = ?";
        return jdbcTemplate.queryForObject(sql, Double.class, cursoId);
    }
    
    // 12. Estudiantes sin certificación
    public List<String> obtenerEstudiantesSinCertificacion() {
        String sql = "SELECT nombre FROM Estudiantes " +
                    "WHERE estudiante_id NOT IN (" +
                    "SELECT i.estudiante_id FROM Inscripciones i " +
                    "JOIN Certificaciones c ON i.inscripcion_id = c.inscripcion_id)";
        return jdbcTemplate.queryForList(sql, String.class);
    }
    
    // 13. Eliminar calificaciones de inscripción
    public void eliminarCalificacionesInscripcion(Long inscripcionId) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_eliminar_calificaciones_inscripcion");
        Map<String, Object> params = new HashMap<>();
        params.put("p_inscripcion_id", inscripcionId);
        jdbcCall.execute(params);
    }
    
    // ==================== VISTAS ====================
    
    // 1. Vista de cursos con detalle
    public List<Map<String, Object>> obtenerCursosDetalle() {
        String sql = "SELECT * FROM vw_cursos_detalle";
        return jdbcTemplate.queryForList(sql);
    }
    
    // 2. Vista de estudiantes inscritos
    public List<Map<String, Object>> obtenerEstudiantesInscritos() {
        String sql = "SELECT * FROM vw_estudiantes_inscritos";
        return jdbcTemplate.queryForList(sql);
    }
    
    // 3. Vista de calificaciones por curso
    public List<Map<String, Object>> obtenerCalificacionesPorCurso() {
        String sql = "SELECT * FROM vw_calificaciones_curso";
        return jdbcTemplate.queryForList(sql);
    }
    
    // 4. Vista de certificaciones
    public List<Map<String, Object>> obtenerCertificaciones() {
        String sql = "SELECT * FROM vw_certificaciones";
        return jdbcTemplate.queryForList(sql);
    }
    
    // 5. Vista de comentarios por curso
    public List<Map<String, Object>> obtenerComentariosPorCurso() {
        String sql = "SELECT * FROM vw_comentarios_curso";
        return jdbcTemplate.queryForList(sql);
    }
    
    // ==================== FUNCIONES ====================
    
    // 1. Total de cursos
    public Integer obtenerTotalCursos() {
        String sql = "SELECT fn_total_cursos() FROM dual";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }
    
    // 2. Nombre completo de estudiante
    public String obtenerNombreCompletoEstudiante(Long estudianteId) {
        String sql = "SELECT fn_nombre_completo_est(?) FROM dual";
        return jdbcTemplate.queryForObject(sql, String.class, estudianteId);
    }
    
    // 3. Promedio de estudiante
    public Double obtenerPromedioEstudiante(Long estudianteId) {
        String sql = "SELECT fn_promedio_estudiante(?) FROM dual";
        return jdbcTemplate.queryForObject(sql, Double.class, estudianteId);
    }
    
    // 4. Inscripciones activas
    public Integer obtenerInscripcionesActivas() {
        String sql = "SELECT fn_inscripciones_activas() FROM dual";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }
    
    // 5. Cantidad de comentarios de un curso
    public Integer obtenerComentariosCurso(Long cursoId) {
        String sql = "SELECT fn_comentarios_curso(?) FROM dual";
        return jdbcTemplate.queryForObject(sql, Integer.class, cursoId);
    }
    
    // ==================== CURSORES ====================
    
    // 1. Cursor de cursos
    public List<String> obtenerCursosConCursor() {
        String sql = "SELECT nombre FROM Cursos ORDER BY curso_id";
        return jdbcTemplate.queryForList(sql, String.class);
    }
    
    // 2. Cursor de estudiantes
    public List<Map<String, Object>> obtenerEstudiantesConCursor() {
        String sql = "SELECT nombre, email FROM Estudiantes ORDER BY estudiante_id";
        return jdbcTemplate.queryForList(sql);
    }
    
    // 3. Cursor de instructores
    public List<String> obtenerInstructoresConCursor() {
        String sql = "SELECT nombre FROM Instructores ORDER BY instructor_id";
        return jdbcTemplate.queryForList(sql, String.class);
    }
    
    // 4. Cursor de evaluaciones
    public List<Map<String, Object>> obtenerEvaluacionesConCursor() {
        String sql = "SELECT tipo, fecha FROM Evaluaciones ORDER BY evaluacion_id";
        return jdbcTemplate.queryForList(sql);
    }
    
    // 5. Cursor de certificaciones
    public List<String> obtenerCertificacionesConCursor() {
        String sql = "SELECT nombre_certificacion FROM Certificaciones ORDER BY certificacion_id";
        return jdbcTemplate.queryForList(sql, String.class);
    }
    
    // 6. Cursor de inscripciones
    public List<Map<String, Object>> obtenerInscripcionesConCursor() {
        String sql = "SELECT inscripcion_id, estado FROM Inscripciones ORDER BY inscripcion_id";
        return jdbcTemplate.queryForList(sql);
    }
    
    // 7. Cursor de comentarios
    public List<String> obtenerComentariosConCursor() {
        String sql = "SELECT comentario FROM Comentarios ORDER BY comentario_id";
        return jdbcTemplate.queryForList(sql, String.class);
    }
}