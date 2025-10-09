package com.example.arquiteturaspring.todos;


import org.springframework.stereotype.Component;

@Component
public class TodoValidator {

    private TodoRepository todoRepository;

    public TodoValidator(TodoRepository todoReposiotry){
        this.todoRepository = todoReposiotry;
    }



    public void validateTodo(TodoEntity todoEntity) {
        if (existsTodoComDescricao(todoEntity.getDescricao())) {
                throw  new IllegalArgumentException("Ja existe uma entidade com essa descrição");
        }
    }

    private boolean existsTodoComDescricao(String descricao){
        return todoRepository.existsByDescricao(descricao);
    }


}
