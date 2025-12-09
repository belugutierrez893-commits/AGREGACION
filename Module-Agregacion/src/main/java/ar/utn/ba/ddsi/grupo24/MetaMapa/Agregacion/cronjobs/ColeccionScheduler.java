package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.cronjobs;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.exceptions.NoColeccionesException;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.exceptions.NoHechosException;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.IColeccionService;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.IHechoService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ColeccionScheduler {

    private static final Logger logger = LoggerFactory.getLogger(ColeccionScheduler.class);

    private final IColeccionService coleccionService;
    private final IHechoService hechoService;

    @Scheduled(fixedRateString = "${scheduler.fixedRate}")
    public void actualizarColecciones() {
        hechoService.actualizarHechosDeEstaticaYDinamica()
                .then(coleccionService.actualizarColecciones())

                .doOnSuccess(numeroColeccionesActualizadas -> {
                    logger.info("\u001B[32mSe actualizaron las {} colecciones del sistema con éxito !\u001B[0m", numeroColeccionesActualizadas);
                })
                .onErrorResume(NoColeccionesException.class, e -> {
                    logger.warn("\u001B[33mNo se encontraron colecciones para actualizar. \u001B[0m");
                    return Mono.empty();
                })
                .doOnError(e -> {
                    logger.error("\u001B[31mError al intentar ejecutar la actualización programada de las colecciones.\u001B[0m", e);
                })

                .subscribe();
    }
}
