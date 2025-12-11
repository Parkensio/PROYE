package com.skillnet.repository;

import com.skillnet.entity.Comentario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ComentarioRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    // CREATE
    public void insertarComentario(Comentario comentario) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_insert_comentario");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_curso_id", comentario.getCursoId());
        params.put("p_estudiante_id", comentario.getEstudianteId());
        params.put("p_comentario", comentario.getComentario());
        params.put("p_fecha", comentario.getFecha());
        
        jdbcCall.execute(params);
    }
    
    // READ
    public List<Comentario> obtenerComentarios() {
        String sql = "SELECT * FROM Comentarios ORDER BY comentario_id";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Comentario c = new Comentario();
            c.setComentarioId(rs.getLong("comentario_id"));
            c.setCursoId(rs.getLong("curso_id"));
            c.setEstudianteId(rs.getLong("estudiante_id"));
            c.setComentario(rs.getString("comentario"));
            c.setFecha(rs.getDate("fecha"));
            return c;
        });
    }
    
    // READ ONE
    public Comentario obtenerComentarioPorId(Long id) {
        String sql = "SELECT * FROM Comentarios WHERE comentario_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Comentario c = new Comentario();
            c.setComentarioId(rs.getLong("comentario_id"));
            c.setCursoId(rs.getLong("curso_id"));
            c.setEstudianteId(rs.getLong("estudiante_id"));
            c.setComentario(rs.getString("comentario"));
            c.setFecha(rs.getDate("fecha"));
            return c;
        }, id);
    }
    
    // UPDATE
    public void actualizarComentario(Comentario comentario) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_update_comentario");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", comentario.getComentarioId());
        params.put("p_curso_id", comentario.getCursoId());
        params.put("p_estudiante_id", comentario.getEstudianteId());
        params.put("p_comentario", comentario.getComentario());
        params.put("p_fecha", comentario.getFecha());
        
        jdbcCall.execute(params);
    }
    
    // DELETE
    public void eliminarComentario(Long id) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_delete_comentario");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", id);
        
        jdbcCall.execute(params);
    }
    
    // Procedimiento: Comentar curso
    public void comentarCurso(Long cursoId, Long estudianteId, String texto) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_comentar_curso");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_curso_id", cursoId);
        params.put("p_est_id", estudianteId);
        params.put("p_texto", texto);
        
        jdbcCall.execute(params);
    }
}