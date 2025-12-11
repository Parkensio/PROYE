package com.skillnet.repository;

import com.skillnet.entity.Estudiante;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import oracle.jdbc.OracleTypes;
import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class EstudianteRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    // CREATE - Insertar estudiante usando procedimiento almacenado
    public void insertarEstudiante(Estudiante estudiante) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_insert_estudiante");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_nombre", estudiante.getNombre());
        params.put("p_apellido", estudiante.getApellido());
        params.put("p_email", estudiante.getEmail());
        params.put("p_telefono", estudiante.getTelefono());
        params.put("p_direccion", estudiante.getDireccion());
        
        jdbcCall.execute(params);
    }
    
    // READ - Obtener todos los estudiantes
    public List<Estudiante> obtenerEstudiantes() {
        String sql = "SELECT * FROM Estudiantes ORDER BY estudiante_id";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Estudiante e = new Estudiante();
            e.setEstudianteId(rs.getLong("estudiante_id"));
            e.setNombre(rs.getString("nombre"));
            e.setApellido(rs.getString("apellido"));
            e.setEmail(rs.getString("email"));
            e.setTelefono(rs.getString("telefono"));
            e.setDireccion(rs.getString("direccion"));
            return e;
        });
    }
    
    // READ - Obtener estudiante por ID
    public Estudiante obtenerEstudiantePorId(Long id) {
        String sql = "SELECT * FROM Estudiantes WHERE estudiante_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Estudiante e = new Estudiante();
            e.setEstudianteId(rs.getLong("estudiante_id"));
            e.setNombre(rs.getString("nombre"));
            e.setApellido(rs.getString("apellido"));
            e.setEmail(rs.getString("email"));
            e.setTelefono(rs.getString("telefono"));
            e.setDireccion(rs.getString("direccion"));
            return e;
        }, id);
    }
    
    // UPDATE - Actualizar estudiante usando procedimiento almacenado
    public void actualizarEstudiante(Estudiante estudiante) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_update_estudiante");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", estudiante.getEstudianteId());
        params.put("p_nombre", estudiante.getNombre());
        params.put("p_apellido", estudiante.getApellido());
        params.put("p_email", estudiante.getEmail());
        params.put("p_telefono", estudiante.getTelefono());
        params.put("p_direccion", estudiante.getDireccion());
        
        jdbcCall.execute(params);
    }
    
    // DELETE - Eliminar estudiante usando procedimiento almacenado
    public void eliminarEstudiante(Long id) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_delete_estudiante");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", id);
        
        jdbcCall.execute(params);
    }
    
    // Procedimiento: Actualizar teléfono
    public void actualizarTelefono(Long id, String nuevoTelefono) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_actualizar_telefono");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", id);
        params.put("p_nuevo_tel", nuevoTelefono);
        
        jdbcCall.execute(params);
    }
    
    // Función: Obtener nombre completo
    public String obtenerNombreCompleto(Long id) {
        String sql = "SELECT fn_nombre_completo_est(?) FROM dual";
        return jdbcTemplate.queryForObject(sql, String.class, id);
    }
    
    // Función: Obtener promedio del estudiante
    public Double obtenerPromedioEstudiante(Long id) {
        String sql = "SELECT fn_promedio_estudiante(?) FROM dual";
        return jdbcTemplate.queryForObject(sql, Double.class, id);
    }
    
    // Procedimiento: Estudiantes sin certificación
    public List<String> obtenerEstudiantesSinCertificacion() {
        String sql = "SELECT nombre FROM Estudiantes " +
                    "WHERE estudiante_id NOT IN " +
                    "(SELECT i.estudiante_id FROM Inscripciones i " +
                    "JOIN Certificaciones c ON i.inscripcion_id=c.inscripcion_id)";
        return jdbcTemplate.queryForList(sql, String.class);
    }
    
    // Esto manda os comentario de un curso
    public Integer obtenerComentariosCurso(Long cursoID) {
        String sql = "SELECT fn_comentarios_curso(?) FROM dual";
        return jdbcTemplate.queryForObject(sql, Integer.class, cursoID);
    }
    
    
}