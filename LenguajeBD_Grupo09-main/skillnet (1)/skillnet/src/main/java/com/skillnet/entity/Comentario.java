package com.skillnet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Entity
@Table(name = "COMENTARIOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comentario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "COMENTARIO_ID")
    private Long comentarioId;
    
    @Column(name = "CURSO_ID")
    private Long cursoId;
    
    @Column(name = "ESTUDIANTE_ID")
    private Long estudianteId;
    
    @Column(name = "COMENTARIO")
    @Lob
    private String comentario;
    
    @Column(name = "FECHA")
    @Temporal(TemporalType.DATE)
    private Date fecha;
}