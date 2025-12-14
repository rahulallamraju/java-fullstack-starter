
package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.demo.model.Todo;
import com.example.demo.repository.TodoRepository;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner seedData(TodoRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Todo(null, "Learn Java", false));
                repo.save(new Todo(null, "Build a REST API", true));
            }
        };
    }
}
