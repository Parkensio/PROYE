package com.skillnet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ESTUDIANTES")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Estudiante {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ESTUDIANTE_ID")
    private Long estudianteId;
    
    @Column(name = "NOMBRE", nullable = false, length = 100)
    private String nombre;
    
    @Column(name = "APELLIDO", length = 100)
    private String apellido;
    
    @Column(name = "EMAIL", nullable = false, unique = true, length = 150)
    private String email;
    
    @Column(name = "TELEFONO", length = 20)
    private String telefono;
    
    @Column(name = "DIRECCION", length = 200)
    private String direccion;
}