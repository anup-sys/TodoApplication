package com.example.todo.controller;

import com.example.todo.entity.Todo;
import com.example.todo.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
@CrossOrigin("*")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    // ✅ Add Task
    @PostMapping
    public Todo add(@RequestBody Todo todo) {
        return service.addTodo(todo);
    }

    // ✅ Get All Tasks
    @GetMapping
    public List<Todo> getAll() {
        return service.getAll();
    }

    // ✅ Delete Task
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted";
    }

    // ✅ Mark Complete
    @PutMapping("/{id}")
    public Todo complete(@PathVariable Long id) {
        return service.markComplete(id);
    }
}