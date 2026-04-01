package mx.edu.universidad.presidentesapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Spring Boot.
 * Levanta el servidor embebido en http://localhost:8080
 */
@SpringBootApplication
public class PresidentesApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PresidentesApiApplication.class, args);
    }
}
