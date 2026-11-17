package com.marczc.practica6.test;

import com.marczc.practica6.model.Alumno;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TestAlumno {
    private static final Logger myLog = LoggerFactory.getLogger(TestAlumno.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void ejecutar() {

        //Insert | transient
        Alumno a = new Alumno(21212192, "Marc", "Zahonero Corbalan", "marc.zahcor.dam2@example.com", 10.00);

        myLog.info("TRANSIENT:");
        myLog.info(a.toString());
        myLog.info("¿Gestionado? {}", entityManager.contains(a));

        // MANAGED
        entityManager.persist(a);

        myLog.info("MANAGED:");
        myLog.info(a.toString());
        myLog.info("¿Gestionado? {}", entityManager.contains(a));

        //Select
        Alumno encontrado = entityManager.find(Alumno.class, a.getId());

        myLog.info("Usuario encontrado:");
        myLog.info(encontrado.toString());


        //Update
        encontrado.setNombre("Aroa");

        entityManager.flush();

        myLog.info("Usuario con nombre cambiado:");
        myLog.info(encontrado.toString());

        // DETACHED
        entityManager.detach(a);

        myLog.info("DETACHED:");
        myLog.info(a.toString());
        myLog.info("¿Gestionado? {}", entityManager.contains(a));


        // Modificamos el alumno separado
        a.setNombre("Marc separado");

        myLog.info("Nombre modificado en DETACHED:");
        myLog.info(a.toString());

        // MERGED
        Alumno alumnoFusionado = entityManager.merge(a);

        myLog.info("MERGED:");
        myLog.info(alumnoFusionado.toString());

        myLog.info("¿Gestionado el original? {}",
                entityManager.contains(a));

        myLog.info("¿Gestionado el fusionado? {}",
                entityManager.contains(alumnoFusionado));

        // DELETE
        Alumno alumnoEliminar = entityManager.find(Alumno.class, alumnoFusionado.getId());

        myLog.info("DELETE:");
        myLog.info("¿Gestionado? {}", entityManager.contains(alumnoEliminar));

        entityManager.remove(alumnoEliminar);

        myLog.info("Alumno eliminado");
    }
}
