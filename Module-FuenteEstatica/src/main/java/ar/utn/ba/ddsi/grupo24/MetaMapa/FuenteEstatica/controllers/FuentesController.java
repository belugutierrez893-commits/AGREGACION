package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.controllers;

 import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.IFuentesService;
 import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.IHechosService;
 import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.impl.FuentesService;
 import org.apache.commons.io.FileUtils;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.http.ResponseEntity;
 import org.springframework.web.bind.annotation.*;
 import org.springframework.web.multipart.MultipartFile;
 import reactor.core.publisher.Mono;

 import java.io.IOException;
 import java.util.Set;

@RestController// springboot instancia nuestro controller
@RequestMapping
public class FuentesController {

    private static final Logger logger = LoggerFactory.getLogger(FuentesController.class);
    private final IFuentesService fuentesService;
    private final IHechosService hechosService;

    //springboot realiza automáticamente la inyección de dependencia (buscar los @Service)
    public FuentesController(IHechosService hechosService, FuentesService fuentesService) {
        this.fuentesService = fuentesService;
        this.hechosService = hechosService;
    }

    @PostMapping("/archivos") // TODO: Ojota. Evitar que un archivo pise archivos viejos con el mismo nombre.
     /*
     * Contenido del POST Request esperado: un archivo a guardar en nuestro sistema.
     * Cada vez que se sube un nuevo archivo, activa nuestro sistema
     * Para que guarde el archivo y lo procese y le extraiga los Hechos para persistirlos en la BD, para exponerselos al Módulo Agregaciones.
     * */
    public void subirUnArchivo(@RequestParam("archivo") MultipartFile file) {
        // queremos guardar el archivo en el file system y luego extraemos los Hechos del contenido del archivo.
        this.fuentesService.subirArchivo(file)
                .doOnError(e ->
                        logger.error("Error al intentar guardar el archivo: ", e))
                .doOnSuccess(a ->
                        logger.info("\u001B[32mSe ha guardado con éxito un nuevo archivo de {}: {} \u001B[0m", FileUtils.byteCountToDisplaySize(file.getSize()), file.getOriginalFilename()))
                .subscribe();
    }

    @GetMapping("/archivos-soportados")
    /*
     * Para que el usuario de la API pueda consultar tipos de archivos que puede subir.
     * */
    public ResponseEntity<Set<String>> getArchivosSoportados() {
        Set<String> soportados = this.fuentesService.getArchivosSoportados();
        return ResponseEntity.ok(soportados);
    }

}
