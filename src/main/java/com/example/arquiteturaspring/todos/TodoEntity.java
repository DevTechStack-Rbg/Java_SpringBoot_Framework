package com.example.arquiteturaspring.todos;


import jakarta.persistence.*;

@Entity
@Table(name ="tb_todo")
public class TodoEntity {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY) // o banco controla a criação da chave primária
   @Column(name = "id")
  private Integer id;

   @Column(name = "descricao")
  private String descricao;

   @Column(name = "fg_concluido")
  private Boolean concluido;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Boolean getConcluido() {
        return concluido;
    }

    public void setConcluido(Boolean concluido) {
        this.concluido = concluido;
    }
}
