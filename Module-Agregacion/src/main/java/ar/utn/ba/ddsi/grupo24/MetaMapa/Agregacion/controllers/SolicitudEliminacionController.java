package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.ModificacionSolicitudInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.SolicitudEliminacionInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.SolicitudDeEliminacionOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.exceptions.NoSolicitudesException;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.exceptions.SolicitudRechazadaPreviamenteException;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.ISolicitudEliminacionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/solicitudes-eliminacion") // TODO: Solo visible para el administrador
@RequiredArgsConstructor
public class SolicitudEliminacionController {

    private final ISolicitudEliminacionService solicitudEliminacionService;

    @PostMapping // TODO: devolver DTOs, no entidades de dominio, no queremos exponer información sensible
    public ResponseEntity<SolicitudDeEliminacionOutputDTO> crearSolicitudEliminacion(@RequestBody SolicitudEliminacionInputDTO dto ) {
        try {
            SolicitudDeEliminacionOutputDTO solicitudDTO = solicitudEliminacionService.crearSolicitudDeEliminacion(dto, 0L); //TODO: FALTA MANDARLE USUARIO RESPONSABLE ID DE FORMA CORRECTA --> CREO QUE SE OBTIENE DE AUTH0
            return ResponseEntity.ok(solicitudDTO);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    @PutMapping("/{id}") // este endpoint permitirá aceptar o rechazar una solicitud --> solo para el Administrador
    public ResponseEntity<SolicitudDeEliminacionOutputDTO> modificarSolicitudEliminacion(
            @PathVariable Long id,
            @RequestBody ModificacionSolicitudInputDTO dto
    ) {
        try {
            SolicitudDeEliminacionOutputDTO solicitudModificadaDTO = solicitudEliminacionService.modificarSolicitudEliminacion(id, dto, 0L); //TODO: FALTA MANDARLE USUARIO RESPONSABLE ID DE FORMA CORRECTA --> CREO QUE SE OBTIENE DE AUTH0
            return ResponseEntity.ok(solicitudModificadaDTO);
        }
        catch (NoSolicitudesException | SolicitudRechazadaPreviamenteException ex) {
            log.error("No se pudo realizar el cambio de estado", ex);
            return ResponseEntity.badRequest().build();
        }
        catch (Exception e) {
            log.error("Error inesperado.", e);
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<SolicitudDeEliminacionOutputDTO>> obtenerSolicitudesEliminacion() {
        try {
            List<SolicitudDeEliminacionOutputDTO> listaDeSolis = solicitudEliminacionService.obtenerTodasSolicitudesEliminacion();
            return ResponseEntity.ok(listaDeSolis);
        } catch (Exception e) {
            log.error("Error inesperado.", e);
            return ResponseEntity.badRequest().build();
        }
    }
}
