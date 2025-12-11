package com.skillnet.repository;

import com.skillnet.entity.Curso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CursoRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    // CREATE
    public void insertarCurso(Curso curso) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_insert_curso");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_nombre", curso.getNombre());
        params.put("p_descripcion", curso.getDescripcion());
        params.put("p_precio", curso.getPrecio());
        params.put("p_instructor_id", curso.getInstructorId());
        params.put("p_categoria_id", curso.getCategoriaId());
        params.put("p_duracion", curso.getDuracion());
        
        jdbcCall.execute(params);
    }
    
    // READ
    public List<Curso> obtenerCursos() {
        String sql = "SELECT * FROM Cursos ORDER BY curso_id";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Curso c = new Curso();
            c.setCursoId(rs.getLong("curso_id"));
            c.setNombre(rs.getString("nombre"));
            c.setDescripcion(rs.getString("descripcion"));
            c.setPrecio(rs.getBigDecimal("precio"));
            c.setInstructorId(rs.getLong("instructor_id"));
            c.setCategoriaId(rs.getLong("categoria_id"));
            c.setDuracion(rs.getString("duracion"));
            return c;
        });
    }
    
    // READ ONE
    public Curso obtenerCursoPorId(Long id) {
        String sql = "SELECT * FROM Cursos WHERE curso_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Curso c = new Curso();
            c.setCursoId(rs.getLong("curso_id"));
            c.setNombre(rs.getString("nombre"));
            c.setDescripcion(rs.getString("descripcion"));
            c.setPrecio(rs.getBigDecimal("precio"));
            c.setInstructorId(rs.getLong("instructor_id"));
            c.setCategoriaId(rs.getLong("categoria_id"));
            c.setDuracion(rs.getString("duracion"));
            return c;
        }, id);
    }
    
    // UPDATE
    public void actualizarCurso(Curso curso) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_update_curso");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", curso.getCursoId());
        params.put("p_nombre", curso.getNombre());
        params.put("p_descripcion", curso.getDescripcion());
        params.put("p_precio", curso.getPrecio());
        params.put("p_instructor_id", curso.getInstructorId());
        params.put("p_categoria_id", curso.getCategoriaId());
        params.put("p_duracion", curso.getDuracion());
        
        jdbcCall.execute(params);
    }
    
    // DELETE
    public void eliminarCurso(Long id) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_delete_curso");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", id);
        
        jdbcCall.execute(params);
    }
    
    // Procedimiento: Cursos por categoría
    public List<String> obtenerCursosPorCategoria(Long categoriaId) {
        String sql = "SELECT nombre FROM Cursos WHERE categoria_id = ?";
        return jdbcTemplate.queryForList(sql, String.class, categoriaId);
    }
    
    // Procedimiento: Contar cursos
    public Integer contarCursos() {
        String sql = "SELECT fn_total_cursos() FROM dual";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }
    
    // Procedimiento: Cursos largos
    public List<String> obtenerCursosLargos(String texto) {
        String sql = "SELECT nombre FROM Cursos WHERE duracion LIKE ?";
        return jdbcTemplate.queryForList(sql, String.class, "%" + texto + "%");
    }
    
    // Función: Cantidad de comentarios de un curso
    public Integer obtenerComentariosCurso(Long cursoId) {
        String sql = "SELECT fn_comentarios_curso(?) FROM dual";
        return jdbcTemplate.queryForObject(sql, Integer.class, cursoId);
    }
    
    // Procedimiento: Promedio de calificaciones por curso
    public Double obtenerPromedioCurso(Long cursoId) {
        String sql = "SELECT AVG(c.puntuacion_obtenida) FROM Calificaciones c " +
                    "JOIN Evaluaciones e ON c.evaluacion_id = e.evaluacion_id " +
                    "WHERE e.curso_id = ?";
        return jdbcTemplate.queryForObject(sql, Double.class, cursoId);
    }
    
    // Vista: Cursos con detalle
    public List<Map<String, Object>> obtenerCursosDetalle() {
        String sql = "SELECT * FROM vw_cursos_detalle";
        return jdbcTemplate.queryForList(sql);
    }
}