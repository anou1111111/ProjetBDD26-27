package fr.insa.toto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class Application extends SpringBootServletInitializer { // necessaire pour le WAR sur Tomcat

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

