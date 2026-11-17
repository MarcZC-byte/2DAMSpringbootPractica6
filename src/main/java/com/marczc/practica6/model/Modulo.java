package com.marczc.practica6.model;

import com.marczc.practica6.enums.Curso;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name = "modulo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Modulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String nombre;

    @Column(nullable = false, length = 4)
    private String codigo;

    @Column(nullable = false, length = 50, name = "horas_semanales")
    private int horasSemanales;

    @Column(nullable = false, length = 50, name = "horas_Totales")
    private int horasTotales;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Curso curso;

    @Column(nullable = false)
    private boolean optativo;

    @Column(nullable = false)
    private boolean activo;

    public Modulo(String nombre, String codigo, int horasSemanales, int horasTotales, Curso curso, boolean optativo, boolean activo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.horasSemanales = horasSemanales;
        this.horasTotales = horasTotales;
        this.curso = curso;
        this.optativo = optativo;
        this.activo = activo;
    }
}
