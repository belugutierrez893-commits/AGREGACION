package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.controllers;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos.EstadisticaOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.services.IEstadisticasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/estadisticas")
public class EstadisticasController {

    private final IEstadisticasService estadisticasService;

    public EstadisticasController(IEstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping
    // obtener archivo csv de estadisticas --> para que Agregaciones lo pueda usar
    public ResponseEntity<EstadisticaOutputDTO> obtenerEstadisticas() {
        return null;
    }

    @GetMapping("/exportacion")
    public ResponseEntity<String> exportarEstadisticas() {
        return null;
    }


}
