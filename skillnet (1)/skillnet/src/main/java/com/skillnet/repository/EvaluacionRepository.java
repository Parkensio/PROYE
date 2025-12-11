package com.skillnet.repository;

import com.skillnet.entity.Evaluacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class EvaluacionRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    // CREATE
    public void insertarEvaluacion(Evaluacion evaluacion) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_insert_evaluacion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_curso_id", evaluacion.getCursoId());
        params.put("p_tipo", evaluacion.getTipo());
        params.put("p_puntuacion_maxima", evaluacion.getPuntuacionMaxima());
        params.put("p_fecha", evaluacion.getFecha());
        
        jdbcCall.execute(params);
    }
    
    // READ
    public List<Evaluacion> obtenerEvaluaciones() {
        String sql = "SELECT * FROM Evaluaciones ORDER BY evaluacion_id";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Evaluacion e = new Evaluacion();
            e.setEvaluacionId(rs.getLong("evaluacion_id"));
            e.setCursoId(rs.getLong("curso_id"));
            e.setTipo(rs.getString("tipo"));
            e.setPuntuacionMaxima(rs.getBigDecimal("puntuacion_maxima"));
            e.setFecha(rs.getDate("fecha"));
            return e;
        });
    }
    
    // READ ONE
    public Evaluacion obtenerEvaluacionPorId(Long id) {
        String sql = "SELECT * FROM Evaluaciones WHERE evaluacion_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Evaluacion e = new Evaluacion();
            e.setEvaluacionId(rs.getLong("evaluacion_id"));
            e.setCursoId(rs.getLong("curso_id"));
            e.setTipo(rs.getString("tipo"));
            e.setPuntuacionMaxima(rs.getBigDecimal("puntuacion_maxima"));
            e.setFecha(rs.getDate("fecha"));
            return e;
        }, id);
    }
    
    // UPDATE
    public void actualizarEvaluacion(Evaluacion evaluacion) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_update_evaluacion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", evaluacion.getEvaluacionId());
        params.put("p_curso_id", evaluacion.getCursoId());
        params.put("p_tipo", evaluacion.getTipo());
        params.put("p_puntuacion_maxima", evaluacion.getPuntuacionMaxima());
        params.put("p_fecha", evaluacion.getFecha());
        
        jdbcCall.execute(params);
    }
    
    // DELETE
    public void eliminarEvaluacion(Long id) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_delete_evaluacion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", id);
        
        jdbcCall.execute(params);
    }
}