/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.skillnet.entity;

/**
 *
 * @author papac
 */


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