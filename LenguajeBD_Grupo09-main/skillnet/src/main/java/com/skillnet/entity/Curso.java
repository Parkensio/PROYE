package com.skillnet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "CURSOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Curso {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CURSO_ID")
    private Long cursoId;
    
    @Column(name = "NOMBRE", nullable = false, length = 150)
    private String nombre;
    
    @Column(name = "DESCRIPCION")
    @Lob
    private String descripcion;
    
    @Column(name = "PRECIO", precision = 10, scale = 2)
    private BigDecimal precio;
    
    @Column(name = "INSTRUCTOR_ID")
    private Long instructorId;
    
    @Column(name = "CATEGORIA_ID")
    private Long categoriaId;
    
    @Column(name = "DURACION", length = 50)
    private String duracion;
}