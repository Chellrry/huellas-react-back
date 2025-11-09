package com.fundacion.fundacion_web.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "personal")
public class Personal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String cargo;
    private String foto;

    @Column(length = 1000)
    private String descripcion;
}
