package com.skillnet.repository;

import com.skillnet.entity.Categoria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CategoriaRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    // CREATE
    public void insertarCategoria(Categoria categoria) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_insert_categoria");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_nombre", categoria.getNombre());
        params.put("p_descripcion", categoria.getDescripcion());
        
        jdbcCall.execute(params);
    }
    
    // READ
    public List<Categoria> obtenerCategorias() {
        String sql = "SELECT * FROM Categorias ORDER BY categoria_id";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Categoria c = new Categoria();
            c.setCategoriaId(rs.getLong("categoria_id"));
            c.setNombre(rs.getString("nombre"));
            c.setDescripcion(rs.getString("descripcion"));
            return c;
        });
    }
    
    // READ ONE
    public Categoria obtenerCategoriaPorId(Long id) {
        String sql = "SELECT * FROM Categorias WHERE categoria_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Categoria c = new Categoria();
            c.setCategoriaId(rs.getLong("categoria_id"));
            c.setNombre(rs.getString("nombre"));
            c.setDescripcion(rs.getString("descripcion"));
            return c;
        }, id);
    }
    
    // UPDATE
    public void actualizarCategoria(Categoria categoria) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_update_categoria");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", categoria.getCategoriaId());
        params.put("p_nombre", categoria.getNombre());
        params.put("p_descripcion", categoria.getDescripcion());
        
        jdbcCall.execute(params);
    }
    
    // DELETE
    public void eliminarCategoria(Long id) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
            .withProcedureName("sp_delete_categoria");
        
        Map<String, Object> params = new HashMap<>();
        params.put("p_id", id);
        
        jdbcCall.execute(params);
    }
}