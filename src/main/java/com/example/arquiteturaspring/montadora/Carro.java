package com.example.arquiteturaspring.montadora;

import java.awt.*;

public class Carro {

    private String modelo;
    private Color color;
    private Motor motor;
    private Montadora montadora;


    public Carro(Motor motor) {
        this.motor = motor;
    }


    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Montadora getMontadora() {
        return montadora;
    }

    public void setMontadora(Montadora montadora) {
        this.montadora = montadora;
    }

    public CarroStatus darIgnicao(Chave chave) {
        System.out.println("Chave: " + chave.getMontadora());
        System.out.println("Carro: " + this.montadora);

        if (this.montadora == null || chave.getMontadora() == null ||
                !this.montadora.equals(chave.getMontadora())) {
            return new CarroStatus("Não é possivel iniciar o carro com esta chave!");
        }

        return new CarroStatus("Carro ligado. Rodando com o motor: " + motor.getModelo() + "   Cavalos:   " + motor.getCavalos()  + "  Cilindros:  " + motor.getCilindros()  + "  Tipo de Motor:  " + motor.getTipoMotor()  + "  Litragem:  " + motor.getLitragem()  );
    }




}
