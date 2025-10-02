package com.example.arquiteturaspring.todo;

import org.springframework.stereotype.Service;

@Service
public class TodoService {

    private TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public TodoEntity salvar (TodoEntity novotodoEntity) {
        return todoRepository.save(novotodoEntity);
    }

    public TodoEntity atualizarTodo(TodoEntity novotodoEntity) {
        return todoRepository.save(novotodoEntity);
    }

    public TodoEntity bucarPorId(Integer id) {
        return todoRepository.findById(id).orElse(null);
    }


}
