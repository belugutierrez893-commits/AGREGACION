package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.dto.DtoInputHecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.dto.DtoOutPutHecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.services.IFuenteDinamicaService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/hechos")
public class HechoController {

    private static final Logger logger = LoggerFactory.getLogger(HechoController.class);

    private final IFuenteDinamicaService hechoService;

    public HechoController(IFuenteDinamicaService hechoService) {
        this.hechoService = hechoService;
    }

    @GetMapping
    public ResponseEntity<List<DtoOutPutHecho>> traerHechos() {
        List<DtoOutPutHecho> hechoList = hechoService.findAll();
        return ResponseEntity.ok(hechoList);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> subirHecho(@RequestPart("hecho") DtoInputHecho dtoHecho,
                                        @RequestPart(value = "multimedia", required = false) List<MultipartFile> multimedia,
                                        @AuthenticationPrincipal Jwt token) {
        logger.info("Request para crear un nuevo hecho: {}", dtoHecho);
        logger.info("Hay {} archivos multimedia adjuntos.", multimedia == null ? 0 : multimedia.size());

        try {
            // Le inyecto el user si está autenticado
            if (token != null) {
                String auth0UserId = token.getClaimAsString("sub");
                dtoHecho.setId_UsuarioOrigen(auth0UserId);
            }
            else{
                dtoHecho.setId_UsuarioOrigen(null);
            }

            List<String> rutasGuardadas = new ArrayList<>();
            if (multimedia != null) {
                rutasGuardadas = hechoService.guardarArchivos(multimedia);
            }
            hechoService.crearHecho(dtoHecho, rutasGuardadas);
            return ResponseEntity.status(201).build();
        } catch (Exception e) {
            logger.error("Error al intentar guardar el hecho.", e);
            return ResponseEntity.status(500).body("Error al guardar el hecho");
        }
    }

    //------------------------------------------------------------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<?> editarHecho(@RequestBody DtoInputHecho dtoInputHecho,
                                         @AuthenticationPrincipal Jwt token, @PathVariable Long id) {
        // Le inyecto el user si está autenticado
        if (token != null) {
            String auth0UserId = token.getClaimAsString("sub");
            dtoInputHecho.setId_UsuarioOrigen(auth0UserId);
        }
        else{
            dtoInputHecho.setId_UsuarioOrigen(null);
        }

        logger.info("Request para editar hecho con id={}: {}", id, dtoInputHecho);
        try {
            DtoOutPutHecho hecho = hechoService.editarHecho(dtoInputHecho, id);
            return ResponseEntity.ok(hecho);
        } catch (IllegalArgumentException e) {
            logger.error("Error al intentar editar el hecho (id={})", id, e);
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarHecho(@PathVariable Long id) {
        try {
            logger.info("Request para eliminar hecho (id={})", id);
            Boolean res = hechoService.eliminarHechoPorId(id);
            return ResponseEntity.ok(res.toString());
        } catch (IllegalArgumentException e) {
            logger.error("Error al intentar eliminar el hecho (id={})", id, e);
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
