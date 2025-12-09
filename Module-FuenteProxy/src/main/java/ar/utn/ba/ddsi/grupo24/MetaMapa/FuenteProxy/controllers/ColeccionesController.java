package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output.ColeccionOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output.HechoProxyDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.FiltroHechosDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.services.HechosService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/colecciones")
public class ColeccionesController {

    private final HechosService hechosService;

    public ColeccionesController(HechosService hechosService) {
        this.hechosService = hechosService;
    }


    @GetMapping
    public Flux<ColeccionOutputDTO> getColecciones() {
        return hechosService.getColecciones();
    }

    @GetMapping("/{id}/hechos")
    public Flux<HechoProxyDTO> getHechosByColeccion(@PathVariable Integer id, @ModelAttribute FiltroHechosDTO filtro) {
        // TODO: Hacer que getHechosByColeccion implemente el filtro.
        return hechosService.getHechosByColeccion(id);
    }



}
