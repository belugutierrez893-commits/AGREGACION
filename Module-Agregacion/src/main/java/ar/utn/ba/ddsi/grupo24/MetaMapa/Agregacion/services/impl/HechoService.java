package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.impl;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.clients.FuentesGeneralClient;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.HechosMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.HechoOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.exceptions.NoHechosException;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Categoria;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories.ICategoriaRepositoryJPA;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories.IColeccionRepositoryJPA;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories.IHechoRepositoryJPA;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories.projections.HechoView;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.IHechoService;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.INormalizadorService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class HechoService implements IHechoService {

    private final FuentesGeneralClient fuentesClient;
    private final IHechoRepositoryJPA hechosRepository;
    private final IColeccionRepositoryJPA coleccionRepository;
    private final INormalizadorService normalizador;

    private static final Logger logger = LoggerFactory.getLogger(HechoService.class);
    private final ICategoriaRepositoryJPA categoriaRepository;

    public Optional<Hecho> findById(Long id) {
        return this.hechosRepository.findById(id);
    }

    //----------------------------------------------------------------------------
    public Flux<Hecho> getHechosDesdeClientes(List<Fuente> fuentes) {
        return Flux.fromIterable(fuentes)
                .parallel()
                .runOn(Schedulers.parallel())
                .flatMap(this.fuentesClient::_getHechosDeFuente)
                .sequential();
    }

    //----------------------------------------------------------------------------
    @Transactional
    public List<Hecho> obtenerTodosLosHechos(Specification<Hecho> filtro, Pageable pageable) {
        return this.obtenerHechosAsociadosCon(Arrays.asList(Fuente.values()), filtro, pageable);
    }
    @Transactional
    public List<Hecho> obtenerTodosLosHechos() {
        return this.obtenerHechosAsociadosCon(Arrays.asList(Fuente.values()));
    }

    //----------------------------------------------------------------------------
    @Transactional
    // OJOTA --> ¡Esta función no es igual que usar fuentesClient.getHechosDeLasFuentes(Fuente... fuentes)!
    public List<Hecho> obtenerHechosAsociadosCon(List<Fuente> fuentes, Specification<Hecho> filtro, Pageable pageable) {
        if (fuentes.contains(Fuente.PROXY))
            this.actualizarHechosAsociadosCon(List.of(Fuente.PROXY)).block();

        // 1. Crear Specification para las fuentes
        Specification<Hecho> specFuentes = (root, query, cb) -> root.get("fuente").in(fuentes);

        // 2. Crear Specification para eliminado
        Specification<Hecho> specNoEliminado = (root, query, cb) -> cb.equal(root.get("eliminado"), false);

        // 3. Combinar todo (Opción moderna Specification.allOf)
        // Esto equivale a un AND entre todos los elementos, ignorando los nulos.
        Specification<Hecho> specFinal = Specification.allOf(specFuentes, specNoEliminado, filtro);

        // 4. Usar findAll
        List<Hecho> hechos = this.hechosRepository.findAll(specFinal, pageable).getContent();
        logger.info("Se obtuvieron {} hechos asociados con las fuentes: {}", hechos.size(), fuentes);
        return hechos;
    }
    @Transactional
    public List<Hecho> obtenerHechosAsociadosCon(List<Fuente> fuentes) {
        if (fuentes.contains(Fuente.PROXY))
            this.actualizarHechosAsociadosCon(List.of(Fuente.PROXY)).block();
        List<Hecho> hechos = this.hechosRepository.findHechosByFuentes(fuentes);
        logger.info("Se obtuvieron {} hechos asociados con las fuentes: {}", hechos.size(), fuentes);
        return hechos;
    }

    //----------------------------------------------------------------------------
    @Transactional
    public List<Hecho> obtenerHechosDeColeccionConFiltro(String handleColeccion, Specification<Hecho> filtro, Pageable pageable) {
        List<Fuente> fuentes = coleccionRepository.findFuentesDeLaColeccion(handleColeccion);
        if (fuentes.contains(Fuente.PROXY))
            this.actualizarHechosAsociadosCon(List.of(Fuente.PROXY)).block(); // actualiza la BD con los nuevos hechos de las fuentes proxy

        List<Hecho> hechos = hechosRepository.findHechosDeColeccion(handleColeccion, pageable, filtro);
        logger.info("Se trajeron {} hechos de la colección con handle={} (paginado={})", hechos.size(), handleColeccion, pageable.isPaged());
        return hechos;
    }

    //----------------------------------------------------------------------------
    public Mono<Void> actualizarHechosDeEstaticaYDinamica() {
        return this.actualizarHechosAsociadosCon(List.of(Fuente.ESTATICA, Fuente.DINAMICA))
                .doOnSuccess(lista -> logger.info("\u001B[32mActualización de hechos completada con éxito.\u001B[0m"))
                .onErrorResume(NoHechosException.class, e -> {
                    logger.warn("\u001B[33mNo se encontraron hechos para actualizar. \u001B[0m");
                    return Mono.empty();
                })
                .doOnError(e -> {
                    logger.error("\u001B[31mError al intentar actualizar los hechos.\u001B[0m", e);
                }).then();
    }

//    @Transactional
//    public List<Hecho> obtenerHechosAsociadosCon(Fuente... fuentes) {
//        return Flux.fromArray(fuentes)
//                .parallel()
//                .runOn(Schedulers.parallel())
//                .map(fuente -> {
//                    if (fuente == Fuente.PROXY) { // solo proxy se agarra en tiempo real --> los demás se traen de la BD --> que se actualiza periódicamente
//                        return this.fuentesClient.getHechosDeFuente(fuente);
//                    }
//                    return Mono.fromCallable(() ->
//                                    this.hechosRepository.findByFuenteAndEliminado(fuente, false))
//                            .subscribeOn(Schedulers.boundedElastic())
//                            .flatMapMany(Flux::fromIterable);
//                })
//                .sequential()
//                .flatMap(fluxHechos -> fluxHechos)
//                .collectList().block();
//    }

    //----------------------------------------------------------------------------
    // Se trae hechos de los clients y los guarda en la BD
    public Mono<Integer> actualizarHechosAsociadosCon(List<Fuente> fuentes) {
        logger.info("\u001B[36mIniciando proceso de actualización de hechos desde fuentes\u001B[0m");
        // debe actualizar los ya existentes si recibe hechos con igual id_api y fuente
        return this.getHechosDesdeClientes(fuentes)
                .collectList()
                .publishOn(Schedulers.boundedElastic())
                .map(listaHechosEntrantes -> {
                    int total_actualizaciones = 0; // la cantidad de Hechos que se actualizarán
                    int total_hechos = listaHechosEntrantes.size();
                    List<Categoria> categorias = this.categoriaRepository.findAll();
                    logger.info("Cantidad total de hechos entrantes: \u001B[32m{}\u001B[0m", total_hechos);
                    logger.info("Comparando hechos entrantes con hechos existentes...");
                    List<HechoView> hechosReducidos = this.hechosRepository.findHechosReducidosByFuentes(fuentes);

                    Map<String, Long> mapaIdentidad = new HashMap<>();
                    Map<String, Categoria> mapaCategoria = new HashMap<>();

                    for (HechoView hechoReducido : hechosReducidos) {
                        String clave = generarClaveUnica(hechoReducido.getFuente(), hechoReducido.getIdExterno(), hechoReducido.getOrigenApiNombre());
                        mapaIdentidad.put(clave, hechoReducido.getId());
                    }

                    for (Categoria categoria : categorias) {
                        mapaCategoria.put(categoria.getNombre(), categoria);
                    }

                    for (Hecho hechoNuevo : listaHechosEntrantes) {
                        // Generamos la clave para el hecho que acaba de llegar
                        String claveNuevo = generarClaveUnica(hechoNuevo.getFuente(), hechoNuevo.getIdExterno(), hechoNuevo.getOrigenApiNombre());

                        String nombreCategoriaEntrante = hechoNuevo.getCategoria().getNombre();

                        if (mapaCategoria.containsKey(nombreCategoriaEntrante)) {
                            hechoNuevo.setCategoria(mapaCategoria.get(nombreCategoriaEntrante));
                        } else {
                            Categoria nuevaCategoria = this.categoriaRepository.save(hechoNuevo.getCategoria());
                            mapaCategoria.put(nombreCategoriaEntrante, nuevaCategoria);
                            hechoNuevo.setCategoria(nuevaCategoria);
                        }

                        // Verificamos si existe en el mapa
                        if (mapaIdentidad.containsKey(claveNuevo)) {
                            Long idExistente = mapaIdentidad.get(claveNuevo);
                            hechoNuevo.setId(idExistente);
                            total_actualizaciones++;
                        }
                    }

                    // ORM actualiza automáticamente donde coincide la PK (Id)
                    this.hechosRepository.saveAll(listaHechosEntrantes);
                    logger.info("Se actualizaron \u001B[32m{}\u001B[0m hechos de los ya existentes", total_actualizaciones);
                    logger.info("Se guardaron \u001B[32m{}\u001B[0m hechos nuevos", total_hechos - total_actualizaciones);
                    return total_actualizaciones;
                });
//        hechosTraidos.forEach(this.normalizador::normalizar); // TODO: normalización
    }

    @Transactional
    public Mono<Hecho> eliminarHecho(Hecho hecho) {
        return Mono.fromCallable(() -> this.hechosRepository.findFirstByEliminadoAndId(false, hecho.getId())).subscribeOn(Schedulers.boundedElastic())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("El hecho no existe")))
                .map(h -> {
                    h.setEliminado(true);
                    return this.hechosRepository.save(h);
                })
                .doOnSuccess(v -> logger.info("Hecho con id={} eliminado correctamente", hecho.getId()))
                .doOnError(e -> logger.error("Error al eliminar el hecho", e));
    }

    private String generarClaveUnica(Fuente fuente, Long idExterno, String origenApiNombre) {
        if (fuente == Fuente.PROXY) {
            return fuente.name() + "|" + (origenApiNombre != null ? origenApiNombre : "null") + "|" + idExterno;
        }
        return fuente.name() + "|" + idExterno;
    }

    //----------------------------------------------------------------------------
    @Transactional
    public HechoOutputDTO modificarHecho(Long id, HechoOutputDTO dto) {
        Hecho hecho = hechosRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Hecho no encontrado"));

        if (dto.getTitulo() != null) hecho.setTitulo(dto.getTitulo());
        if (dto.getDescripcion() != null) hecho.setDescripcion(dto.getDescripcion());
        if (dto.getCategoria() != null) {
            // Si la categoría existe, usarla; si no, crearla
            Categoria categoria = categoriaRepository.findByNombre(dto.getCategoria());
            if (categoria == null) {
                categoria = categoriaRepository.save(new Categoria(dto.getCategoria()));
            }

            hecho.setCategoria(categoria);
        }
        if (dto.getPaths_multimedia() != null) hecho.setMultimedias(dto.getPaths_multimedia());
        if (dto.getUbicacion() != null) {
            hecho.setLatitud(dto.getUbicacion().getLatitud());
            hecho.setLongitud(dto.getUbicacion().getLongitud());
        }

        hecho.setFechaModificacion(LocalDateTime.now());

        Hecho hechoActualizado = hechosRepository.save(hecho);
        return HechosMapper.toDTO(hechoActualizado, null);
    }

}
