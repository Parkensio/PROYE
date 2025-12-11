
package com.skillnet.repository;

import com.skillnet.entity.Instructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class InstructorRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    // CREATE
    public void insertarInstructor(Instructor instructor) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_insert_instructor");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_nombre", instructor.getNombre());
        params.put("p_apellido", instructor.getApellido());
        params.put("p_email", instructor.getEmail());
        params.put("p_telefono", instructor.getTelefono());
        params.put("p_biografia", instructor.getBiografia());
        
        jdbcCall.execute(params);
    }
    
    // READ
    public List<Instructor> obtenerInstructores() {
        String sql = "SELECT * FROM Instructores ORDER BY instructor_id";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Instructor i = new Instructor();
            i.setInstructorId(rs.getLong("instructor_id"));
            i.setNombre(rs.getString("nombre"));
            i.setApellido(rs.getString("apellido"));
            i.setEmail(rs.getString("email"));
            i.setTelefono(rs.getString("telefono"));
            i.setBiografia(rs.getString("biografia"));
            return i;
        });
    }
    
    // READ ONE
    public Instructor obtenerInstructorPorId(Long id) {
        String sql = "SELECT * FROM Instructores WHERE instructor_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Instructor i = new Instructor();
            i.setInstructorId(rs.getLong("instructor_id"));
            i.setNombre(rs.getString("nombre"));
            i.setApellido(rs.getString("apellido"));
            i.setEmail(rs.getString("email"));
            i.setTelefono(rs.getString("telefono"));
            i.setBiografia(rs.getString("biografia"));
            return i;
        }, id);
    }
    
    // UPDATE
    public void actualizarInstructor(Instructor instructor) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_update_instructor");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", instructor.getInstructorId());
        params.put("p_nombre", instructor.getNombre());
        params.put("p_apellido", instructor.getApellido());
        params.put("p_email", instructor.getEmail());
        params.put("p_telefono", instructor.getTelefono());
        params.put("p_biografia", instructor.getBiografia());
        
        jdbcCall.execute(params);
    }
    
    // DELETE
    public void eliminarInstructor(Long id) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_delete_instructor");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", id);
        
        jdbcCall.execute(params);
    }
}