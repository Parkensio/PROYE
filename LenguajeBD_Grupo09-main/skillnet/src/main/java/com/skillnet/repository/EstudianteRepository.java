package com.skillnet.repository;

import com.skillnet.entity.Estudiante;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ConnectionCallback;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class EstudianteRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // CREATE - mantenemos el SP para insertar (SimpleJdbcCall o Callable)
    public void insertarEstudiante(Estudiante estudiante) {
        jdbcTemplate.execute((ConnectionCallback<Void>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_insert_estudiante(?,?,?,?,?)}")) {
                cs.setString(1, estudiante.getNombre());
                cs.setString(2, estudiante.getApellido());
                cs.setString(3, estudiante.getEmail());
                cs.setString(4, estudiante.getTelefono());
                cs.setString(5, estudiante.getDireccion());
                cs.execute();
            }
            return null;
        });
    }

    // READ - todos los estudiantes (procedimiento que devuelve result set)
    public List<Estudiante> obtenerEstudiantes() {
        return jdbcTemplate.execute((ConnectionCallback<List<Estudiante>>) conn -> {
            List<Estudiante> list = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_get_estudiantes()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) {
                        Estudiante e = new Estudiante();
                        e.setEstudianteId(rs.getLong("estudiante_id"));
                        e.setNombre(rs.getString("nombre"));
                        e.setApellido(rs.getString("apellido"));
                        e.setEmail(rs.getString("email"));
                        e.setTelefono(rs.getString("telefono"));
                        e.setDireccion(rs.getString("direccion"));
                        list.add(e);
                    }
                }
            }
            return list;
        });
    }

    // READ - por id
    public Estudiante obtenerEstudiantePorId(Long id) {
        return jdbcTemplate.execute((ConnectionCallback<Estudiante>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_get_estudiante_por_id(?)}")) {
                cs.setLong(1, id);
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    if (rs.next()) {
                        Estudiante e = new Estudiante();
                        e.setEstudianteId(rs.getLong("estudiante_id"));
                        e.setNombre(rs.getString("nombre"));
                        e.setApellido(rs.getString("apellido"));
                        e.setEmail(rs.getString("email"));
                        e.setTelefono(rs.getString("telefono"));
                        e.setDireccion(rs.getString("direccion"));
                        return e;
                    }
                }
            }
            return null;
        });
    }

    // UPDATE
    public void actualizarEstudiante(Estudiante estudiante) {
        jdbcTemplate.execute((ConnectionCallback<Void>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_update_estudiante(?,?,?,?,?,?)}")) {
                cs.setLong(1, estudiante.getEstudianteId());
                cs.setString(2, estudiante.getNombre());
                cs.setString(3, estudiante.getApellido());
                cs.setString(4, estudiante.getEmail());
                cs.setString(5, estudiante.getTelefono());
                cs.setString(6, estudiante.getDireccion());
                cs.execute();
            }
            return null;
        });
    }

    // DELETE
    public void eliminarEstudiante(Long id) {
        jdbcTemplate.execute((ConnectionCallback<Void>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_delete_estudiante(?)}")) {
                cs.setLong(1, id);
                cs.execute();
            }
            return null;
        });
    }

    // actualizarTelefono
    public void actualizarTelefono(Long id, String nuevoTelefono) {
        jdbcTemplate.execute((ConnectionCallback<Void>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_actualizar_telefono(?,?)}")) {
                cs.setLong(1, id);
                cs.setString(2, nuevoTelefono);
                cs.execute();
            }
            return null;
        });
    }

    // obtener nombre completo (procedimiento que retorna SELECT nombre_completo)
    public String obtenerNombreCompleto(Long id) {
        return jdbcTemplate.execute((ConnectionCallback<String>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_get_nombre_completo_est(?)}")) {
                cs.setLong(1, id);
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    if (rs.next()) return rs.getString("nombre_completo");
                }
            }
            return null;
        });
    }

    // obtener promedio (procedimiento que retorna SELECT promedio)
    public Double obtenerPromedioEstudiante(Long id) {
        return jdbcTemplate.execute((ConnectionCallback<Double>) conn -> {
            try (CallableStatement cs = conn.prepareCall("{call sp_get_promedio_estudiante(?)}")) {
                cs.setLong(1, id);
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    if (rs.next()) return rs.getDouble("promedio");
                }
            }
            return null;
        });
    }

    // estudiantes sin certificación
    public List<String> obtenerEstudiantesSinCertificacion() {
        return jdbcTemplate.execute((ConnectionCallback<List<String>>) conn -> {
            List<String> list = new ArrayList<>();
            try (CallableStatement cs = conn.prepareCall("{call sp_get_estudiantes_sin_certificacion()}")) {
                boolean hasRs = cs.execute();
                if (hasRs) try (ResultSet rs = cs.getResultSet()) {
                    while (rs.next()) {
                        list.add(rs.getString("nombre"));
                    }
                }
            }
            return list;
        });
    }
}