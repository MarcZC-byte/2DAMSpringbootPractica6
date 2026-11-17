package com.marczc.practica6;

import com.marczc.practica6.test.TestAlumno;
import com.marczc.practica6.test.TestPractica6;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Practica6Application {

    public static void main(String[] args) {
        SpringApplication.run(Practica6Application.class, args);
    }

    @Bean
    public CommandLineRunner run (TestAlumno tfRunner){
        return args -> {
            tfRunner.ejecutar();
        };
    }
}
