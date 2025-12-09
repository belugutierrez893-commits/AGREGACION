package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.dtos.HechoDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.dtos.PaginadaDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.IHechosService;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.impl.FuentesService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/hechos")
public class HechosController {

    private static final Logger logger = LoggerFactory.getLogger(HechosController.class);
    private final IHechosService hechosService;

    public HechosController(IHechosService hechosService) {
        this.hechosService = hechosService;
    }

    @GetMapping
    public Flux<HechoDTO> devolverTodosLosHechos(
//            @PageableDefault(page = 0, size = 20, sort = "id", direction = Sort.Direction.ASC)
//            Pageable pageable // Esta API lo consume Agregacion, no el View, asi que 0-based indexing no molesta, quizás sea hasta mejor
    ) throws IOException {
        return hechosService.obtenerTodosLosHechos(Pageable.unpaged());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HechoDTO> devolverHechoPorId(@PathVariable Long id) throws IOException {
        HechoDTO dto = hechosService.obtenerPorId(id);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> eliminarHecho(@PathVariable Long id) {
        return this.hechosService.eliminarPorId(id)
                .doOnError(e -> logger.error("Error al intentar eliminar el Hecho con id={}", id, e))
                .doOnSuccess(v -> logger.info("Eliminado Hecho con id={} exitosamente!", id));
    }


    // endpoint para refrescar la lista de hechos manualmente
    // la semántica REST dice que GET siempre te trae la versión más reciente del recurso.
//    @GetMapping("/refrescar") // TODO: Este endpoint no es REST. En realidad ni debería existir. Pero lo dejamos para facilitar las pruebas.
//    public ResponseEntity<Boolean> refrescarListaHechos() throws IOException {
//        try {
//            var res = this.hechosService.refrescarListaHechos();
//            return ResponseEntity.ok(res);
//        } catch (IOException e) {
//            return ResponseEntity.internalServerError().body(Boolean.FALSE); // TODO: Se podría mejorar
//        }
//    }

}
