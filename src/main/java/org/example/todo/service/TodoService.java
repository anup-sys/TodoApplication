package com.example.todo.service;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository repo;

    public TodoService(TodoRepository repo) {
        this.repo = repo;
    }

    public Todo addTodo(Todo todo) {
        return repo.save(todo);
    }

    public List<Todo> getAll() {
        return repo.findAll();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Todo markComplete(Long id) {
        Todo todo = repo.findById(id).orElseThrow();
        todo.setCompleted(true);
        return repo.save(todo);
    }
}