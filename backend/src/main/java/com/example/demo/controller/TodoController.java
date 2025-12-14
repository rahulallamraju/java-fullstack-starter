
package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import com.example.demo.model.Todo;
import com.example.demo.repository.TodoRepository;

@RestController
@RequestMapping("/api")
public class TodoController {
    private final TodoRepository repo;
    public TodoController(TodoRepository repo) { this.repo = repo; }

    @GetMapping("/health")
    public String health() { return "OK"; }

    @GetMapping("/todos")
    public List<Todo> list() { return repo.findAll(); }

    @PostMapping("/todos")
    public Todo create(@RequestBody Todo t) { return repo.save(t); }

    @PutMapping("/todos/{id}")
    public Todo update(@PathVariable Long id, @RequestBody Todo t) {
        t.setId(id);
        return repo.save(t);
    }

    @DeleteMapping("/todos/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
