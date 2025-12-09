package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test-auth")
public class TestController {

    @GetMapping
    public String test(@RequestHeader("Authorization") String authHeader) {
        System.out.println(authHeader);
        return "hola";
    }
}
