package com.marczc.practica6.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name = "alumno")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50, unique = true)
    private int nia;

    @Column(nullable = false, length = 50)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String apellidos;

    @Column(nullable = false, length = 100, unique = true)
    private String email;

    @Column(nullable = false, precision = 4, scale = 2)
    private BigDecimal notaMediaCursoAnterior;

    public Alumno(int nia, String nombre, String apellidos, String email, double notaMediaCursoAnterior) {
        this.nia = nia;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.notaMediaCursoAnterior = BigDecimal.valueOf(notaMediaCursoAnterior);
    }
}
