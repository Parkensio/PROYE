
package com.skillnet.repository;

import com.skillnet.entity.Calificacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CalificacionRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    // CREATE
    public void insertarCalificacion(Calificacion calificacion) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_insert_calificacion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_inscripcion_id", calificacion.getInscripcionId());
        params.put("p_evaluacion_id", calificacion.getEvaluacionId());
        params.put("p_puntuacion_obtenida", calificacion.getPuntuacionObtenida());
        params.put("p_fecha", calificacion.getFecha());
        
        jdbcCall.execute(params);
    }
    
    // READ
    public List<Calificacion> obtenerCalificaciones() {
        String sql = "SELECT * FROM Calificaciones ORDER BY calificacion_id";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Calificacion c = new Calificacion();
            c.setCalificacionId(rs.getLong("calificacion_id"));
            c.setInscripcionId(rs.getLong("inscripcion_id"));
            c.setEvaluacionId(rs.getLong("evaluacion_id"));
            c.setPuntuacionObtenida(rs.getBigDecimal("puntuacion_obtenida"));
            c.setFecha(rs.getDate("fecha"));
            return c;
        });
    }
    
    // READ ONE
    public Calificacion obtenerCalificacionPorId(Long id) {
        String sql = "SELECT * FROM Calificaciones WHERE calificacion_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Calificacion c = new Calificacion();
            c.setCalificacionId(rs.getLong("calificacion_id"));
            c.setInscripcionId(rs.getLong("inscripcion_id"));
            c.setEvaluacionId(rs.getLong("evaluacion_id"));
            c.setPuntuacionObtenida(rs.getBigDecimal("puntuacion_obtenida"));
            c.setFecha(rs.getDate("fecha"));
            return c;
        }, id);
    }
    
    // UPDATE
    public void actualizarCalificacion(Calificacion calificacion) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_update_calificacion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", calificacion.getCalificacionId());
        params.put("p_inscripcion_id", calificacion.getInscripcionId());
        params.put("p_evaluacion_id", calificacion.getEvaluacionId());
        params.put("p_puntuacion_obtenida", calificacion.getPuntuacionObtenida());
        params.put("p_fecha", calificacion.getFecha());
        
        jdbcCall.execute(params);
    }
    
    // DELETE
    public void eliminarCalificacion(Long id) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_delete_calificacion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", id);
        
        jdbcCall.execute(params);
    }
    
    // Procedimiento: Registrar calificación segura
    public void registrarCalificacionSegura(Long inscripcionId, Long evaluacionId, Double puntuacion) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_registrar_calificacion_segura");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_inscripcion_id", inscripcionId);
        params.put("p_evaluacion_id", evaluacionId);
        params.put("p_puntuacion", puntuacion);
        
        jdbcCall.execute(params);
    }
    
    // Procedimiento: Eliminar calificaciones de inscripción
    public void eliminarCalificacionesInscripcion(Long inscripcionId) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_eliminar_calificaciones_inscripcion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_inscripcion_id", inscripcionId);
        
        jdbcCall.execute(params);
    }
}