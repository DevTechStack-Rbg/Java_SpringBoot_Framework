package com.example.arquiteturaspring.montadora.configuration;

import com.example.arquiteturaspring.montadora.Motor;
import com.example.arquiteturaspring.montadora.TipoMotor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration // Dizer que essa classe alguns bean que irao ser configurados e precisam ser gerenciados
public class MontadoraConfiguration {


        @Bean(name = "motorAspirado")
        //@Primary
        public Motor motorAspirado(){
            var motor = new Motor();
            motor.setCavalos(129);
            motor.setCilindros(4);
            motor.setModelo("XPTO-0000");
            motor.setLitragem(2.0);
            motor.setTipoMotor(TipoMotor.ASPIRADO);
            return motor;
        }


    @Bean(name = "motorEletrico")
    public Motor motoEletrico(){

        var motor = new Motor();
        motor.setCavalos(110);
        motor.setCilindros(3);
        motor.setModelo("TH10-1111");
        motor.setLitragem(2.0);
        motor.setTipoMotor(TipoMotor.ELETRICO);
        return motor;
    }

    @Bean(name = "motorTurbo")
    public Motor motorTurbo(){

        var motor = new Motor();
        motor.setCavalos(300);
        motor.setCilindros(8);
        motor.setModelo("GFRT-6532");
        motor.setLitragem(3.0);
        motor.setTipoMotor(TipoMotor.TURBO);
        return motor;
    }

}
