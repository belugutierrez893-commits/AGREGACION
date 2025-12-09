package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.ICategoriaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final ICategoriaService categoriaService;

    public CategoriaController(ICategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public List<String> obtenerCategorias() {
        return this.categoriaService.buscarTodas();
    }
}
