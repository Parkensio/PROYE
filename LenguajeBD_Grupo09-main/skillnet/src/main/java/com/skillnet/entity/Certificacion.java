
package com.skillnet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Entity
@Table(name = "CERTIFICACIONES")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Certificacion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CERTIFICACION_ID")
    private Long certificacionId;
    
    @Column(name = "INSCRIPCION_ID")
    private Long inscripcionId;
    
    @Column(name = "FECHA_EMISION")
    @Temporal(TemporalType.DATE)
    private Date fechaEmision;
    
    @Column(name = "NOMBRE_CERTIFICACION", length = 150)
    private String nombreCertificacion;
}