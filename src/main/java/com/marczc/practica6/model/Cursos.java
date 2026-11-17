package com.marczc.practica6.model;

import com.marczc.practica6.enums.Turno;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name = "curso")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Cursos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String ciclo;

    @Column(nullable = false, length = 50)
    private String aula;


    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Turno turno;

    public Cursos(String nombre, String ciclo, String aula, Turno turno) {
        this.nombre = nombre;
        this.ciclo = ciclo;
        this.aula = aula;
        this.turno = turno;
    }
}
