package com.example.arquiteturaspring.todos;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TodoService {


    private TodoRepository todoRepository;
    private TodoValidator todoValidator;
    private MailSender mailSender;

    public TodoService(TodoRepository todoRepository, TodoValidator todoValidator, MailSender mailSender) { //injeção de dependencia via construtor
        this.todoRepository = todoRepository;
        this.todoValidator = todoValidator;
        this.mailSender = mailSender;
    }


   public TodoEntity salvar(TodoEntity novoTodoEntity) {

        todoValidator.validateTodo(novoTodoEntity);
       String status = novoTodoEntity.getConcluido() == Boolean.TRUE ? "concluido" : "Não finalizada";
       mailSender.enviar("todo" + novoTodoEntity.getDescricao() + "Foi para" + status);

       return todoRepository.save(novoTodoEntity);

   }
        public void atualizar(TodoEntity novoTodoEntity) {
        todoRepository.save(novoTodoEntity);
        String status = novoTodoEntity.getConcluido() == Boolean.TRUE ? "concluido" : "Não finalizada";
        mailSender.enviar("todo" + novoTodoEntity.getDescricao() + "Foi para" + status);

        }

        public TodoEntity buscarPorId(Integer id) {

        return  todoRepository.findById(id).orElse(null);
        }


}
