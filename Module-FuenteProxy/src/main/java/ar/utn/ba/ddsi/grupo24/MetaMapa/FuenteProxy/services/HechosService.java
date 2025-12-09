package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.FuenteMetaMapaClient;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.FiltroHechosDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.HechoMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output.ColeccionOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output.HechoProxyDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.FuenteClient;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output.SolicitudEliminacionOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities.HechoEliminado;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities.OrigenAPI;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.repositories.IHechosEliminadosRepositoryJPA;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class HechosService implements IHechosService {

    private static final Logger logger = LoggerFactory.getLogger(HechosService.class);
    private final List<FuenteClient> fuentesClient;
    private final IHechosEliminadosRepositoryJPA hechosEliminadosRepository;

    private final Map<OrigenAPI, FuenteClient> clientsMap = new HashMap<>();

    public HechosService(List<FuenteClient> fuentesClient, IHechosEliminadosRepositoryJPA hechosEliminadosRepository) {
        this.hechosEliminadosRepository = hechosEliminadosRepository;
        this.fuentesClient = fuentesClient;

        fuentesClient.forEach(client ->
            clientsMap.put(client.getEnum(), client) // inicializa el diccionario populándolo automáticamente
        );
    }

    public Flux<HechoProxyDTO> getHechos(Pageable pageable, FiltroHechosDTO filtro) {

        int page = 0; // entenderlo como offset
        int per_page = 0; // cantidad total de elementos pedidos --> lo mejor sería distribuirlo por la cantidad total de clientes

        if (pageable.isPaged()) {
            page = pageable.getPageNumber();
            per_page = pageable.getPageSize();
        }

//        int cantidadDeClients = fuentesClient.size();
//        int hechosPorClient = (int) ((double) per_page / cantidadDeClients); // (trunca el resultado de la division)

        logger.info("Clientes ({}): {}", fuentesClient.size(), fuentesClient.stream().map(FuenteClient::getEnum).toList());
        logger.info("Comenzando solicitud de hechos a las fuentes externas...");
        if (pageable.isPaged()) {
            logger.info("Datos de paginación: { page: {}, per_page: {}}", page, per_page);
        }
        logger.info("Datos de filtro: {}", filtro);

        // itera sobre todas las fuentes para obtener todos los hechos
        Flux<HechoProxyDTO> flujo = Flux.fromIterable(fuentesClient)
                .flatMap( client -> {
                    AtomicLong count = new AtomicLong(0L);
                    logger.info("Fuente {}: Solicitando hechos de la fuente...", client.getEnum());
                    return client.getHechos(filtro)
                            .doOnNext(v -> count.incrementAndGet())
                            .doOnComplete(() -> logger.info("Fuente {}: Se han recibido {} hechos.", client.getEnum(), count.get()));
                })
                // A continuación aplico paginación y filtrado de hechos eliminados
                .publishOn(Schedulers.boundedElastic())
                .filter(dto ->
                    !hechosEliminadosRepository.existsHechoEliminadoByIdAPIAndOrigenAPI(dto.getId_api(), dto.getOrigenApiNombre())
                );

        if (pageable.isPaged()) {
                flujo = flujo
                        .skip((long) page * per_page)  // TODO: se puede optimizar probablemente
                        .take(per_page);
        }

        return flujo.onErrorResume(e -> {
            logger.error("Error al obtener los hechos: ", e);
            return Flux.error(e);
        });
    }



    //GET HECHOS ASOCIADOS A UNA COLECCION
    public Flux<HechoProxyDTO> getHechosByColeccion(Integer id_coleccion)
    {
        return Flux.empty(); // TODO: implementar getHechosByColeccion
    }

    //ELIMINAR HECHO
    public Mono<Void> eliminarHecho(Integer id_api, OrigenAPI origenAPI, String justificacion) {
        // Recordatorio: cada FuenteClient se encarga de convertir los DTOs de entrada al formato HechoProxyDTO
        // el Service funciona como un router, redirige los datos según el origen de la API que pidamos
        FuenteClient client = clientsMap.get(origenAPI);

        if (client.esInstanciaMetamapa()) { // si es una instancia de FuenteMetaMapaClient, también tenemos que enviarle una solicitud de eliminación
            logger.info("Enviando solicitud de eliminación a la instancia de MetaMapa para el hecho id_api={} en la API {}", id_api, origenAPI);
            SolicitudEliminacionOutputDTO soli = SolicitudEliminacionOutputDTO.builder()
                    .mensajeJustificativo(justificacion != null ? justificacion : "")
                    .id_hecho_metamapa(Long.valueOf(id_api))
                    .api_instancia_metamapa(origenAPI)
                    .build();
            ((FuenteMetaMapaClient) client).solicitarEliminacion(soli);

        }

        return client
                .getHechoById(id_api)
                .map(HechoMapper::toHechoEliminado)
                .publishOn(Schedulers.boundedElastic())
                .map(he -> {
                    HechoEliminado res = hechosEliminadosRepository.save(he);
                    logger.info("Se ha registrado exitosamente el hecho {}[id={}] como eliminado!", res.getOrigenAPI(), res.getIdAPI());
                    return Mono.empty();
                })
                .onErrorResume(e -> {
                    logger.error("Error al registrar el hecho eliminado: {}", e.getMessage());
                    return Mono.empty();
                })
                .then();
    }

    /*
    * Está bien que nos manejemos con DTOs en el service
    * por que nos comunicamos con los Clients, y
    * solamente tenemos que pasarle los datos al controller
    * */
    public Flux<ColeccionOutputDTO> getColecciones() {
        return Flux.empty(); // TODO
    }

}
