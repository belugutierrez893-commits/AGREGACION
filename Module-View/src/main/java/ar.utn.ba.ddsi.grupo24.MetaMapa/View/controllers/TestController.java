package ar.utn.ba.ddsi.grupo24.MetaMapa.View.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.TestService;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
@RequestMapping("/test")
public class TestController {
    @Autowired
    TestService testService;

    @GetMapping
    public String test(Model model) {
        return "Test/test"; // sin layout, directo al template
    }

    @GetMapping("/auth")
    public String testAuth(Model model) {
        String saludo = testService.getSaludo();
        model.addAttribute("saludo", saludo);
        return "Test/testAuth";
    }
}
