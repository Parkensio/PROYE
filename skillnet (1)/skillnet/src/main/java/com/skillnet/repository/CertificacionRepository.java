package com.skillnet.repository;

import com.skillnet.entity.Certificacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CertificacionRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    // CREATE
    public void insertarCertificacion(Certificacion certificacion) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_insert_certificacion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_inscripcion_id", certificacion.getInscripcionId());
        params.put("p_fecha_emision", certificacion.getFechaEmision());
        params.put("p_nombre_certificacion", certificacion.getNombreCertificacion());
        
        jdbcCall.execute(params);
    }
    
    // READ
    public List<Certificacion> obtenerCertificaciones() {
        String sql = "SELECT * FROM Certificaciones ORDER BY certificacion_id";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Certificacion c = new Certificacion();
            c.setCertificacionId(rs.getLong("certificacion_id"));
            c.setInscripcionId(rs.getLong("inscripcion_id"));
            c.setFechaEmision(rs.getDate("fecha_emision"));
            c.setNombreCertificacion(rs.getString("nombre_certificacion"));
            return c;
        });
    }
    
    // READ ONE
    public Certificacion obtenerCertificacionPorId(Long id) {
        String sql = "SELECT * FROM Certificaciones WHERE certificacion_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Certificacion c = new Certificacion();
            c.setCertificacionId(rs.getLong("certificacion_id"));
            c.setInscripcionId(rs.getLong("inscripcion_id"));
            c.setFechaEmision(rs.getDate("fecha_emision"));
            c.setNombreCertificacion(rs.getString("nombre_certificacion"));
            return c;
        }, id);
    }
    
    // UPDATE
    public void actualizarCertificacion(Certificacion certificacion) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_update_certificacion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", certificacion.getCertificacionId());
        params.put("p_inscripcion_id", certificacion.getInscripcionId());
        params.put("p_fecha_emision", certificacion.getFechaEmision());
        params.put("p_nombre_certificacion", certificacion.getNombreCertificacion());
        
        jdbcCall.execute(params);
    }
    
    // DELETE
    public void eliminarCertificacion(Long id) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_delete_certificacion");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", id);
        
        jdbcCall.execute(params);
    }
    
    // Procedimiento: Certificaciones emitidas hoy
    public List<String> obtenerCertificacionesHoy() {
        String sql = "SELECT nombre_certificacion FROM Certificaciones " +
                    "WHERE TRUNC(fecha_emision) = TRUNC(SYSDATE)";
        return jdbcTemplate.queryForList(sql, String.class);
    }
}