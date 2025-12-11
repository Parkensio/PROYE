package com.skillnet.repository;

import com.skillnet.entity.Inscripcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class InscripcionRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    // CREATE
    public void insertarInscripcion(Inscripcion inscripcion) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_insert_inscripcion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_estudiante_id", inscripcion.getEstudianteId());
        params.put("p_curso_id", inscripcion.getCursoId());
        params.put("p_fecha_inscripcion", inscripcion.getFechaInscripcion());
        params.put("p_estado", inscripcion.getEstado());
        
        jdbcCall.execute(params);
    }
    
    // READ
    public List<Inscripcion> obtenerInscripciones() {
        String sql = "SELECT * FROM Inscripciones ORDER BY inscripcion_id";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Inscripcion i = new Inscripcion();
            i.setInscripcionId(rs.getLong("inscripcion_id"));
            i.setEstudianteId(rs.getLong("estudiante_id"));
            i.setCursoId(rs.getLong("curso_id"));
            i.setFechaInscripcion(rs.getDate("fecha_inscripcion"));
            i.setEstado(rs.getString("estado"));
            return i;
        });
    }
    
    // READ ONE
    public Inscripcion obtenerInscripcionPorId(Long id) {
        String sql = "SELECT * FROM Inscripciones WHERE inscripcion_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Inscripcion i = new Inscripcion();
            i.setInscripcionId(rs.getLong("inscripcion_id"));
            i.setEstudianteId(rs.getLong("estudiante_id"));
            i.setCursoId(rs.getLong("curso_id"));
            i.setFechaInscripcion(rs.getDate("fecha_inscripcion"));
            i.setEstado(rs.getString("estado"));
            return i;
        }, id);
    }
    
    // UPDATE
    public void actualizarInscripcion(Inscripcion inscripcion) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_update_inscripcion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", inscripcion.getInscripcionId());
        params.put("p_estudiante_id", inscripcion.getEstudianteId());
        params.put("p_curso_id", inscripcion.getCursoId());
        params.put("p_fecha_inscripcion", inscripcion.getFechaInscripcion());
        params.put("p_estado", inscripcion.getEstado());
        
        jdbcCall.execute(params);
    }
    
    // DELETE
    public void eliminarInscripcion(Long id) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_delete_inscripcion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", id);
        
        jdbcCall.execute(params);
    }
    
    // Procedimiento: Finalizar inscripción
    public void finalizarInscripcion(Long id) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_finalizar_inscripcion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", id);
        
        jdbcCall.execute(params);
    }
    
    // Función: Inscripciones activas
    public Integer obtenerInscripcionesActivas() {
        String sql = "SELECT fn_inscripciones_activas() FROM dual";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }
}