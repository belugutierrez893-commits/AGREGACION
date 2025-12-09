package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.controllers;//package ar.utn.ba.ddsi.grupo24.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.CriteriosMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.CriteriosDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.HechoOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.ColeccionInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.ColeccionOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.PaginadaOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.IColeccionService;

import jakarta.annotation.Nullable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequestMapping("/colecciones")
public class ColeccionController {

    private final IColeccionService coleccionService;

    public ColeccionController(IColeccionService coleccionService) {
        this.coleccionService = coleccionService;
    }

    //------------------------------------------------------------
    //Como persona visualizadora, deseo navegar todos los hechos disponibles de una colección.
    @GetMapping("/{handle}")
    public ColeccionOutputDTO obtenerColeccionXhandle(
            @PathVariable String handle,
            @RequestParam(defaultValue = "100", name = "limiteHechos") int limiteHechosMuestra // --> preferentemente un número pequeño --> es una pequeña muestra del contenido de la colección
    ) {
        return this.coleccionService.obtenerColeccion(handle, limiteHechosMuestra);
    }

    //------------------------------------------------------------
//    @PostMapping("/{handle}/filtrar")
//    public List<HechoOutputDTO> filtrarColeccion(@PathVariable String handle, List<CriteriosDTO> filtros) {
//        return this.coleccionService.filtrar(handle, filtros);
//    }

    //------------------------------------------------------------
    //Como persona administradora, deseo crear una colección
    @PostMapping()
    public ResponseEntity<ColeccionOutputDTO> crearColeccion(
            @RequestBody ColeccionInputDTO coleccion
    ) {
        ColeccionOutputDTO resultado = coleccionService.crearColeccion(coleccion);
        return ResponseEntity.ok(resultado);
    }

    //------------------------------------------------------------
    // OPERACIONES CRUD SOLO PAL ADMIN
    @PutMapping("/{handle}")
    public ColeccionOutputDTO modificarColeccion(
            @RequestBody ColeccionInputDTO coleccion,
            @PathVariable String handle
    ) {
        return coleccionService.modificarColeccion(coleccion, handle);
    }

    //------------------------------------------------------------
    // OPERACIONES CRUD SOLO PAL ADMIN
    @DeleteMapping("/{handle}")
    public Mono<Void> eliminarColeccion(@PathVariable String handle) {
        return coleccionService.eliminarColeccion(handle);
    }

    //------------------------------------------------------------
    // limiteHechos es la cantidad de hechos por colección
    @GetMapping
    public PaginadaOutputDTO<ColeccionOutputDTO> obtenerColecciones(
            @PageableDefault(page = 0, size = 20, sort = "handle", direction = Sort.Direction.ASC)
            Pageable pageable, // TODO: IMPLEMENTAR FILTROS
            @RequestParam(defaultValue = "3", name = "limiteHechos") int limiteHechosMuestraPorColeccion // --> preferentemente un número pequeño --> es una pequeña muestra del contenido de la colección
    ) {
        return coleccionService.obtenerColecciones(pageable, limiteHechosMuestraPorColeccion);
    }

    //------------------------------------------------------------
    //Como persona visualizadora, deseo navegar los hechos disponibles de una colección, aplicando filtros
    @GetMapping("/{handle}/hechos")
    public Flux<HechoOutputDTO> obtenerHechosDeColeccion(
            @PathVariable String handle,
            @PageableDefault(page = 0, size = 20, sort = "id", direction = Sort.Direction.ASC) Pageable pageable,
            @RequestParam(required = false) Boolean paginado,
            @ModelAttribute CriteriosDTO criteriosInputDTO,
            @RequestParam(defaultValue = "false", name = "navegacion_curada") Boolean navegacion_curada
    ){
        Pageable paginacion = Boolean.FALSE.equals(paginado) ? Pageable.unpaged() : pageable;
        return coleccionService.obtenerHechosEnColeccion(handle, paginacion, criteriosInputDTO, navegacion_curada);
    }
}
