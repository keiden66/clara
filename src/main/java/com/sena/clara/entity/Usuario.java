    package com.sena.clara.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity 
@Data 
@Table(name = "usuarios") 
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) 
    private String nombre;

    @Column(nullable = false)
    private Integer edad;

    @Column(nullable = false)
    private String correo;
}