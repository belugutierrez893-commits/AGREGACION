package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.clients;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;


@Component
public class FuentesGeneralClient implements IFuentesGeneralClient {

    private static final Logger logger = LoggerFactory.getLogger(FuentesGeneralClient.class);
    private final Map<Fuente, IFuenteClient> fuentesMap = new HashMap<>();

    public FuentesGeneralClient(List<IFuenteClient> fuentesClients) {
        fuentesClients.forEach(fuente -> fuentesMap.put(fuente.getTipoFuente(), fuente));
    }

    public IFuenteClient getClient(Fuente fuente) {
        IFuenteClient client = fuentesMap.get(fuente);
        if (client == null) {
            logger.error("No existe cliente para la fuente: {}", fuente);
        }
        return client;
    }

//    public List<IFuenteClient> obtenerFuentes(Fuente... listaFuentes) {
//        return Arrays.stream(listaFuentes).map(fuentesMap::get).toList();
//    }
//
//    public List<IFuenteClient> todasLasFuentes() {
//        return fuentesMap.values().stream().toList();
//    }

    public Flux<Hecho> _getHechosDeFuente(Fuente fuente) {
        AtomicLong contador = new AtomicLong(0);
        return this.getClient(fuente).traerHechosDeFuente()
                .doOnNext(h -> contador.incrementAndGet())
                .onErrorResume(e -> {
                    logger.error("\u001B[31mNo se pudo obtener datos de la fuente: {}. Error: {}\u001B[0m", fuente, e.getMessage());
                    return Flux.empty();
                })
                .doOnComplete(() -> {
                    logger.info("Se han obtenido {} hechos de la fuente: \u001B[36m{}.\u001B[0m",
                            contador.get() == 0 ? "\u001B[31m"+contador.get()+"\u001B[0m" : "\u001B[32m"+contador.get()+"\u001B[0m",
                            fuente.name());
                });
    }
    // Se trae entidades en lugar de dtos, así como lo hace JpaRepository. Tiene sentido.

    public Flux<Hecho> _getHechosDeLasFuentes(Fuente... listaFuentes) {
        return Flux.fromArray(listaFuentes)
                .parallel().runOn(Schedulers.parallel())
                .flatMap(this::_getHechosDeFuente)
                .sequential();
    }

    public Flux<Hecho> _getHechosDeTodasLasFuentes() {
        return this._getHechosDeLasFuentes(Fuente.values());
    }

}
