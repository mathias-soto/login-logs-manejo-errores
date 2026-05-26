package com.semana1.ProyectoSeguridad.AuthService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private static final Logger logger =
            LoggerFactory.getLogger(AuthService.class);

    public String loginMessage() {

        logger.info("Usuario ingresó correctamente");

        return "El login se hizo bien denos las decimas";
    }

    public String errorExample() {

        logger.error("Usuario/Contraseña Incorrecta");

        throw new RuntimeException("/ Este es un error simulado");
    }
}