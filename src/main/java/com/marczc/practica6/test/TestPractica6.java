package com.marczc.practica6.test;

import com.marczc.practica6.enums.Curso;
import com.marczc.practica6.enums.Turno;
import com.marczc.practica6.model.Alumno;
import com.marczc.practica6.model.Cursos;
import com.marczc.practica6.model.Modulo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TestPractica6 {
    private static final Logger myLog = LoggerFactory.getLogger(TestPractica6.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void ejecutar(){

        Alumno a = new Alumno(98312092,"Marc", "Zahonero Corbalan", "marc.zahonero.dam2@example.com", 10.00);
        myLog.info(a.toString());

        entityManager.persist(a);

        myLog.info(a.toString());

        Cursos c = new Cursos("DAW 2", "DAW", "B1", Turno.VESPERTINO);

        myLog.info(a.toString());

        entityManager.persist(a);

        myLog.info(a.toString());


        Modulo m = new Modulo("Acceso a Datos", "AD01", 5, 222, Curso.SEGUNDO, false, true);
        myLog.info(m.toString());

        entityManager.persist(m);

        myLog.info(m.toString());
    }

}
