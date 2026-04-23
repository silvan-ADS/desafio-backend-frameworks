package com.desafio.springboot.services;

import org.springframework.stereotype.Service;

@Service
public class UserServices {
    public String ListarMensagem() {
        return "Regra de negócio processada pelo Service do springboot";
    }
}