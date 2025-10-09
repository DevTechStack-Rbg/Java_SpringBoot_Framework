package com.example.arquiteturaspring.montadora.Api;

import com.example.arquiteturaspring.montadora.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class TesteFabricaController {

    @Autowired
    @Turbo
    private Motor motor;

    @PostMapping("/Honda")
    public CarroStatus ligarCarro(@RequestBody Chave chave){
        var carro = new HondaHRV(motor);
        return carro.darIgnicao(chave);
    }

    @PostMapping("/Toyota")
    public CarroStatus ligarCarro2(@RequestBody Chave chave){
        var carro = new Toyota(motor);
        return carro.darIgnicao(chave);
    }

}
