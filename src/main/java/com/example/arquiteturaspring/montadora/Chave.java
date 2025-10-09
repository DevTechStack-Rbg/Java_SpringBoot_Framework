package com.example.arquiteturaspring.montadora;

import org.springframework.beans.factory.annotation.Autowired;

public class Chave {
    private Montadora montadora;
    private String tipo;

    public Chave(Montadora montadora) {
        this.montadora = montadora;
    }


    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Montadora getMontadora() {
        return montadora;
    }

    public void setMontadora(Montadora montadora) {
        this.montadora = montadora;
    }

    public String toString() {
        return "Chave{" +
                "montadora=" + montadora +
                '}';
    }

}
