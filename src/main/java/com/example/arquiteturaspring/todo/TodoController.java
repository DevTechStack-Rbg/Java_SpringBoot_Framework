package com.example.arquiteturaspring.todo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/todo")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping
    public TodoEntity salvar(@RequestBody TodoEntity todoEntity) {
        return todoService.salvar(todoEntity);
    }

    @PutMapping("/{id}")
    public TodoEntity atualizar(@PathVariable("id") Integer id, @RequestBody TodoEntity todoEntity) {
        todoEntity.setId(id);
        return todoService.atualizarTodo(todoEntity);
    }

    @GetMapping("/{id}")
    public TodoEntity buscarPorId(@PathVariable("id") Integer id) {
        return todoService.bucarPorId(id);
    }
}