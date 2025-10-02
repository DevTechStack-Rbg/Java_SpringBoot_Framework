package com.example.arquiteturaspring.todo;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_todo")
public class TodoEntity {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;


        @Column (name = "descricao")
        private String descricao;

        @Column(name = "fl_concluido")
        private boolean fl_concluido;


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

    public boolean isFl_concluido() {
        return fl_concluido;
    }

    public void setFl_concluido(boolean fl_concluido) {
        this.fl_concluido = fl_concluido;
    }
}
