package com.semana1.ProyectoSeguridad.AuthController;

import com.semana1.ProyectoSeguridad.AuthService.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @Autowired
    private AuthService authService;

        @GetMapping("/home")
    public String home() {
        return authService.loginMessage();
    }

        @GetMapping("/error")
    public String errorTest() {
        return authService.errorExample();
    }
}
