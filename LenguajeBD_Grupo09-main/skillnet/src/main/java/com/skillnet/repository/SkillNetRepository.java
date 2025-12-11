package com.skillnet.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.ConnectionCallback;

import java.sql.*;
import java.util.*;

@Repository
public class SkillNetRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ==================== PROCEDIMIENTOS ====================

    // Cursos por categoría (SP)
    public List<String> obtenerCursosPorCategoria(Long categoriaId) {
        return jdbcTemplate.execute((ConnectionCallback<List<String>>) conn -> {
            List<String> list = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_get_cursos_por_categoria(?)}")) {
                cs.setLong(1, categoriaId);
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) list.add(rs.getString("nombre"));
                }
            }
            return list;
        });
    }

    // Estudiantes por curso (SP)
    public List<Map<String, Object>> obtenerEstudiantesPorCurso(Long cursoId) {
        return jdbcTemplate.execute((ConnectionCallback<List<Map<String, Object>>>) conn -> {
            List<Map<String, Object>> result = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_get_estudiantes_por_curso(?)}")) {
                cs.setLong(1, cursoId);
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        row.put("nombre", rs.getString("nombre"));
                        row.put("apellido", rs.getString("apellido"));
                        result.add(row);
                    }
                }
            }
            return result;
        });
    }

    // Contar cursos activos (SP)
    public Integer contarCursosActivos() {
        return jdbcTemplate.execute((ConnectionCallback<Integer>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_count_cursos()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    if (rs.next()) return rs.getInt("total");
                }
            }
            return 0;
        });
    }

    // Eliminar inscripciones inactivas (SP)
    public void eliminarInscripcionesInactivas() {
        jdbcTemplate.execute((ConnectionCallback<Void>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_eliminar_inscripciones_inactivas()}")) {
                cs.execute();
            }
            return null;
        });
    }

    // Finalizar inscripción (SP)
    public void finalizarInscripcion(Long inscripcionId) {
        jdbcTemplate.execute((ConnectionCallback<Void>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_finalizar_inscripcion(?)}")) {
                cs.setLong(1, inscripcionId);
                cs.execute();
            }
            return null;
        });
    }

    // Registrar calificación segura (SP)
    public void registrarCalificacionSegura(Long inscripcionId, Long evaluacionId, Double puntuacion) {
        jdbcTemplate.execute((ConnectionCallback<Void>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_registrar_calificacion(?, ?, ?)}")) {
                cs.setLong(1, inscripcionId);
                cs.setLong(2, evaluacionId);
                cs.setDouble(3, puntuacion);
                cs.execute();
            }
            return null;
        });
    }

    // Actualizar teléfono estudiante (SP)
    public void actualizarTelefonoEstudiante(Long estudianteId, String telefono) {
        jdbcTemplate.execute((ConnectionCallback<Void>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_actualizar_telefono(?, ?)}")) {
                cs.setLong(1, estudianteId);
                cs.setString(2, telefono);
                cs.execute();
            }
            return null;
        });
    }

    // Obtener cursos largos (SP)
    public List<String> obtenerCursosLargos(String texto) {
        return jdbcTemplate.execute((ConnectionCallback<List<String>>) conn -> {
            List<String> list = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_get_cursos_largos(?)}")) {
                cs.setString(1, texto);
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) list.add(rs.getString("nombre"));
                }
            }
            return list;
        });
    }

    // Obtener certificaciones hoy (SP)
    public List<String> obtenerCertificacionesHoy() {
        return jdbcTemplate.execute((ConnectionCallback<List<String>>) conn -> {
            List<String> list = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_get_certificaciones_hoy()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) list.add(rs.getString("estudiante"));
                }
            }
            return list;
        });
    }

    // Comentar curso (SP)
    public void comentarCurso(Long cursoId, Long estudianteId, String comentario) {
        jdbcTemplate.execute((ConnectionCallback<Void>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_comentar_curso(?, ?, ?)}")) {
                cs.setLong(1, cursoId);
                cs.setLong(2, estudianteId);
                cs.setString(3, comentario);
                cs.execute();
            }
            return null;
        });
    }

    // Promedio de curso (SP)
    public Double calcularPromedioCurso(Long cursoId) {
        return jdbcTemplate.execute((ConnectionCallback<Double>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_calcular_promedio_curso(?)}")) {
                cs.setLong(1, cursoId);
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    if (rs.next()) return rs.getDouble(1);
                }
            }
            return 0.0;
        });
    }

    // Obtener estudiantes sin certificación (SP)
    public List<String> obtenerEstudiantesSinCertificacion() {
        return jdbcTemplate.execute((ConnectionCallback<List<String>>) conn -> {
            List<String> list = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_get_estudiantes_sin_certificacion()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) list.add(rs.getString("estudiante"));
                }
            }
            return list;
        });
    }

    // Eliminar calificaciones de inscripción (SP)
    public void eliminarCalificacionesInscripcion(Long inscripcionId) {
        jdbcTemplate.execute((ConnectionCallback<Void>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_eliminar_calificaciones(?)}")) {
                cs.setLong(1, inscripcionId);
                cs.execute();
            }
            return null;
        });
    }

    // ==================== VISTAS ====================

    // Cursos detalle (SP que consulta vista)
    public List<Map<String, Object>> obtenerCursosDetalle() {
        return jdbcTemplate.execute((ConnectionCallback<List<Map<String, Object>>>) conn -> {
            List<Map<String, Object>> out = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_get_cursos_detalle()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    ResultSetMetaData md = rs.getMetaData();
                    int cols = md.getColumnCount();
                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        for (int i = 1; i <= cols; i++) row.put(md.getColumnLabel(i), rs.getObject(i));
                        out.add(row);
                    }
                }
            }
            return out;
        });
    }

    // Estudiantes inscritos (SP que consulta vista)
    public List<Map<String, Object>> obtenerEstudiantesInscritos() {
        return jdbcTemplate.execute((ConnectionCallback<List<Map<String, Object>>>) conn -> {
            List<Map<String, Object>> out = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_get_estudiantes_inscritos()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    ResultSetMetaData md = rs.getMetaData();
                    int cols = md.getColumnCount();
                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        for (int i = 1; i <= cols; i++) row.put(md.getColumnLabel(i), rs.getObject(i));
                        out.add(row);
                    }
                }
            }
            return out;
        });
    }

    // Calificaciones por curso (SP que consulta vista)
    public List<Map<String, Object>> obtenerCalificacionesPorCurso() {
        return jdbcTemplate.execute((ConnectionCallback<List<Map<String, Object>>>) conn -> {
            List<Map<String, Object>> out = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_get_calificaciones_curso()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    ResultSetMetaData md = rs.getMetaData();
                    int cols = md.getColumnCount();
                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        for (int i = 1; i <= cols; i++) row.put(md.getColumnLabel(i), rs.getObject(i));
                        out.add(row);
                    }
                }
            }
            return out;
        });
    }

    // Certificaciones (SP que consulta vista)
    public List<Map<String, Object>> obtenerCertificaciones() {
        return jdbcTemplate.execute((ConnectionCallback<List<Map<String, Object>>>) conn -> {
            List<Map<String, Object>> out = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_get_certificaciones()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    ResultSetMetaData md = rs.getMetaData();
                    int cols = md.getColumnCount();
                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        for (int i = 1; i <= cols; i++) row.put(md.getColumnLabel(i), rs.getObject(i));
                        out.add(row);
                    }
                }
            }
            return out;
        });
    }

    // Comentarios por curso (SP que consulta vista)
    public List<Map<String, Object>> obtenerComentariosPorCurso() {
        return jdbcTemplate.execute((ConnectionCallback<List<Map<String, Object>>>) conn -> {
            List<Map<String, Object>> out = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_get_comentarios_curso()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    ResultSetMetaData md = rs.getMetaData();
                    int cols = md.getColumnCount();
                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        for (int i = 1; i <= cols; i++) row.put(md.getColumnLabel(i), rs.getObject(i));
                        out.add(row);
                    }
                }
            }
            return out;
        });
    }

    // ==================== FUNCIONES ====================

    // Total cursos (función)
    public Integer obtenerTotalCursos() {
        return jdbcTemplate.execute((ConnectionCallback<Integer>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{? = call fn_total_cursos()}")) {
                cs.registerOutParameter(1, Types.INTEGER);
                cs.execute();
                return cs.getInt(1);
            }
        });
    }

    // Nombre completo estudiante (función)
    public String obtenerNombreCompletoEstudiante(Long estudianteId) {
        return jdbcTemplate.execute((ConnectionCallback<String>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{? = call fn_nombre_completo(?)}")) {
                cs.registerOutParameter(1, Types.VARCHAR);
                cs.setLong(2, estudianteId);
                cs.execute();
                return cs.getString(1);
            }
        });
    }

    // Promedio estudiante (función)
    public Double obtenerPromedioEstudiante(Long estudianteId) {
        return jdbcTemplate.execute((ConnectionCallback<Double>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{? = call fn_promedio_estudiante(?)}")) {
                cs.registerOutParameter(1, Types.DOUBLE);
                cs.setLong(2, estudianteId);
                cs.execute();
                return cs.getDouble(1);
            }
        });
    }

    // Inscripciones activas (función)
    public Integer obtenerInscripcionesActivas() {
        return jdbcTemplate.execute((ConnectionCallback<Integer>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{? = call fn_inscripciones_activas()}")) {
                cs.registerOutParameter(1, Types.INTEGER);
                cs.execute();
                return cs.getInt(1);
            }
        });
    }

    // Comentarios curso (función)
    public Integer obtenerComentariosCurso(Long cursoId) {
        return jdbcTemplate.execute((ConnectionCallback<Integer>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{? = call fn_comentarios_curso(?)}")) {
                cs.registerOutParameter(1, Types.INTEGER);
                cs.setLong(2, cursoId);
                cs.execute();
                return cs.getInt(1);
            }
        });
    }

    // ==================== CURSORES ====================

    // Cursos con cursor (SP)
    public List<String> obtenerCursosConCursor() {
        return jdbcTemplate.execute((ConnectionCallback<List<String>>) conn -> {
            List<String> list = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_cursor_cursos()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) list.add(rs.getString("nombre"));
                }
            }
            return list;
        });
    }

    // Estudiantes con cursor (SP)
    public List<Map<String, Object>> obtenerEstudiantesConCursor() {
        return jdbcTemplate.execute((ConnectionCallback<List<Map<String, Object>>>) conn -> {
            List<Map<String, Object>> out = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_cursor_estudiantes()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        row.put("id", rs.getLong("id"));
                        row.put("nombre", rs.getString("nombre"));
                        row.put("apellido", rs.getString("apellido"));
                        row.put("email", rs.getString("email"));
                        out.add(row);
                    }
                }
            }
            return out;
        });
    }

    // Instructores con cursor (SP)
    public List<String> obtenerInstructoresConCursor() {
        return jdbcTemplate.execute((ConnectionCallback<List<String>>) conn -> {
            List<String> list = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_cursor_instructores()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) list.add(rs.getString("nombre"));
                }
            }
            return list;
        });
    }

    // Evaluaciones con cursor (SP)
    public List<Map<String, Object>> obtenerEvaluacionesConCursor() {
        return jdbcTemplate.execute((ConnectionCallback<List<Map<String, Object>>>) conn -> {
            List<Map<String, Object>> out = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_cursor_evaluaciones()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    ResultSetMetaData md = rs.getMetaData();
                    int cols = md.getColumnCount();
                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        for (int i = 1; i <= cols; i++) row.put(md.getColumnLabel(i), rs.getObject(i));
                        out.add(row);
                    }
                }
            }
            return out;
        });
    }

    // Certificaciones con cursor (SP)
    public List<String> obtenerCertificacionesConCursor() {
        return jdbcTemplate.execute((ConnectionCallback<List<String>>) conn -> {
            List<String> list = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_cursor_certificaciones()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) list.add(rs.getString("codigo"));
                }
            }
            return list;
        });
    }

    // Inscripciones con cursor (SP)
    public List<Map<String, Object>> obtenerInscripcionesConCursor() {
        return jdbcTemplate.execute((ConnectionCallback<List<Map<String, Object>>>) conn -> {
            List<Map<String, Object>> out = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_cursor_inscripciones()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    ResultSetMetaData md = rs.getMetaData();
                    int cols = md.getColumnCount();
                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        for (int i = 1; i <= cols; i++) row.put(md.getColumnLabel(i), rs.getObject(i));
                        out.add(row);
                    }
                }
            }
            return out;
        });
    }

    // Comentarios con cursor (SP)
    public List<String> obtenerComentariosConCursor() {
        return jdbcTemplate.execute((ConnectionCallback<List<String>>) conn -> {
            List<String> list = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_cursor_comentarios()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) list.add(rs.getString("contenido"));
                }
            }
            return list;
        });
    }
}