package com.skillnet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Entity
@Table(name = "INSCRIPCIONES")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inscripcion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "INSCRIPCION_ID")
    private Long inscripcionId;
    
    @Column(name = "ESTUDIANTE_ID")
    private Long estudianteId;
    
    @Column(name = "CURSO_ID")
    private Long cursoId;
    
    @Column(name = "FECHA_INSCRIPCION")
    @Temporal(TemporalType.DATE)
    private Date fechaInscripcion;
    
    @Column(name = "ESTADO", length = 50)
    private String estado;
}