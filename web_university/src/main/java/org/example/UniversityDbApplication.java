package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Точка входа Spring Boot приложения.
 * @SpringBootApplication включает автоконфигурацию, сканирование компонентов
 * и настройку веб-сервера (встроенный Tomcat на порту 8080).
 */
@SpringBootApplication
public class UniversityDbApplication {

    public static void main(String[] args) {
        SpringApplication.run(UniversityDbApplication.class, args);
    }
}
