package com.example.arquiteturaspring.montadora;

import java.awt.*;

public class Toyota extends Carro{
    public    Toyota (Motor motor) {
        super(motor);
        setModelo("corola");
        setColor(Color.BLACK);
        setMontadora(Montadora.TOYOTA);
    }




}
