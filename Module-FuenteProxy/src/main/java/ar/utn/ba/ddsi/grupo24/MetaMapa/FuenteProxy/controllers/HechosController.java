package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.FiltroHechosDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output.HechoProxyDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities.OrigenAPI;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.services.HechosService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/hechos")
public class HechosController {

    private final HechosService hechosService;

    public HechosController(HechosService hechosService) {
        this.hechosService = hechosService;
    }


    @GetMapping
    Flux<HechoProxyDTO> getHechos( // permite streaming item-por-item
//                                   @PageableDefault(page = 0, size = 20, sort = "id", direction = Sort.Direction.DESC)
//                                   Pageable pageable,
                                   @ModelAttribute FiltroHechosDTO filtro)
    {
        return hechosService.getHechos(Pageable.unpaged(), filtro); // TODO: falta embebir el resultado en un PaginaDTO.... o quizás no.
    }

    @DeleteMapping
    public Mono<Void> eliminarHecho(@RequestParam("id_api") Integer id_hecho_api, @RequestParam("api_nombre") OrigenAPI origenAPI, @RequestBody(required = false) String justificacion) {
        // recibe un body opcional con el motivo de la eliminación adjuntado, eso permite que se puedan resolver las solicitudes de eliminaciones que se enviarán a la API externa MetaMapaXYZ
        return hechosService.eliminarHecho(id_hecho_api, origenAPI, justificacion); // TODO: Cómo manejamos el tema de la propagación de errores ???
    }


}
