package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.CriteriosMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.HechosMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.CriteriosDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.HechoOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.IHechoService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hechos")
public class HechosController {

    private final IHechoService hechoService;

    public HechosController(IHechoService hechoService) {
        this.hechoService = hechoService;
    }


    /// ESTE ENDPOINT QUIZÁS NO DEBA EXISTIR
    @GetMapping
    public List<HechoOutputDTO> getHechos(
            @PageableDefault(page = 0, size = 20, sort = "id", direction = Sort.Direction.ASC) Pageable pageable,
            @ModelAttribute CriteriosDTO criteriosFiltro
    ) {
        System.out.println(criteriosFiltro.getUsuarioId());
        return this.hechoService.obtenerTodosLosHechos(CriteriosMapper.toHechoSpec(criteriosFiltro), pageable)
                .stream()
                .map(hecho -> HechosMapper.toDTO(hecho, null))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<HechoOutputDTO> getHechoById(@PathVariable Long id) {
        return this.hechoService.findById(id)
                .map(hecho -> HechosMapper.toDTO(hecho, null))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //Chequear
    @PutMapping("/{id}")
    public ResponseEntity<HechoOutputDTO> modificarHecho(
            @PathVariable Long id,
            @RequestBody HechoOutputDTO dto
    ) {
        HechoOutputDTO actualizado = hechoService.modificarHecho(id, dto);
        return ResponseEntity.ok(actualizado);
    }

}
