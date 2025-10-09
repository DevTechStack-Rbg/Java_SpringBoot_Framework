package com.example.arquiteturaspring.todos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/todos") // url  para acesso do controller -> @RequestMapping, Define uma URL padrão para acessar o controller
public class TodoController {

    private TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping
    public TodoEntity salvar(@RequestBody TodoEntity todo) { //@RequestBody, transforma o Json enviado atravez da requisição em um objeto da classe TodoEntity
        return todoService.salvar(todo);
    }
        /*
        1- Requisição HTTP enviada para o endpoint
        2- Spring faz a desserialização
            - O Spring, usando o mecanismo de desserialização do Jackson, automaticamente transforma esse JSON no objeto TodoEntity, por causa da anotação @RequestBody.
        > Neste momento, a variável todoEntity já está preenchida com os dados do JSON.
        3. Seu método salvar é chamado
            - Agora que todoEntity está preenchido, o Spring chama seu método salvar() passando o objeto como argumento.
        4. Lógica do seu método é executada
            - Neste ponto, você ainda não salvou nada no banco. Apenas recebeu o objeto.
            - A chamada todoService.salvar(todoEntity) é quem provavelmente faz a persistência no banco.
        5. O serviço salva no banco
            - Dentro de todoService.salvar(...), você provavelmente chama algo como repository.save(todoEntity), que aí sim realiza o INSERT ou UPDATE no banco de dados.
        6. Retorno da entidade
            - Após salvar, você retorna o objeto salvo (possivelmente agora com o id preenchido, dependendo da sua configuração de persistência).
         */


        @PutMapping("{id}")
        public TodoEntity atualizar(@PathVariable("id") Integer id, @RequestBody TodoEntity todoEntity ) {
            todoEntity.setId(id);
            return todoService.salvar(todoEntity);
        }

        @GetMapping({"{id}"})
        public TodoEntity buscarPorId(@PathVariable("id") Integer id) {
            return todoService.buscarPorId(id);
        }




}
