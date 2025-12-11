package com.skillnet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "CALIFICACIONES")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Calificacion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CALIFICACION_ID")
    private Long calificacionId;
    
    @Column(name = "INSCRIPCION_ID")
    private Long inscripcionId;
    
    @Column(name = "EVALUACION_ID")
    private Long evaluacionId;
    
    @Column(name = "PUNTUACION_OBTENIDA", precision = 5, scale = 2)
    private BigDecimal puntuacionObtenida;
    
    @Column(name = "FECHA")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    
    
}
