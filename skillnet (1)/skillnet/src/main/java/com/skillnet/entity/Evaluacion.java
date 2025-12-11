package com.skillnet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "EVALUACIONES")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Evaluacion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EVALUACION_ID")
    private Long evaluacionId;
    
    @Column(name = "CURSO_ID")
    private Long cursoId;
    
    @Column(name = "TIPO", length = 50)
    private String tipo;
    
    @Column(name = "PUNTUACION_MAXIMA", precision = 5, scale = 2)
    private BigDecimal puntuacionMaxima;
    
    @Column(name = "FECHA")
    @Temporal(TemporalType.DATE)
    private Date fecha;
}