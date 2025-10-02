package com.example.arquiteturaspring.todo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component // Pai de todos os outros components especificos
public class TodoValidator {


    private TodoRepository todoRepository;

    public TodoValidator(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }
    public void validar(TodoEntity todoEntity) {
        if(existsByDescricao(todoEntity.getDescricao())) {
            throw new IllegalArgumentException("ja existe um todo com essa descrição");
        }
    }

    private boolean existsByDescricao(String descricao) {
        return todoRepository.existsByDescricao(descricao);
    }
}
