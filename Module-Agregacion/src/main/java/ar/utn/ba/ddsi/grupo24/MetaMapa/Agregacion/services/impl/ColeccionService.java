package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.CriteriosMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.ColeccionInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.ColeccionMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.CriteriosDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.ColeccionOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.HechoOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.HechosMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.PaginadaOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.exceptions.NoColeccionesException;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso.EnumAlgoritmoConsenso;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories.IColeccionRepositoryJPA;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories.IHechoRepositoryJPA;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Coleccion;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.IColeccionService;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.IHechoService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ColeccionService implements IColeccionService {

    private final IHechoRepositoryJPA hechoRepository;
    private final IColeccionRepositoryJPA coleccionRepository;
    private final IHechoService hechoService;

    //    @Override
    @Transactional
    public ColeccionOutputDTO crearColeccion(ColeccionInputDTO dto) {
        Coleccion coleccion = ColeccionMapper.toEntity(dto);
        log.info("Fuentes asociadas a la nueva colección: {}", coleccion.getFuentes());
        List<Hecho> hechos = hechoService.obtenerHechosAsociadosCon(coleccion.getFuentes());
        log.info("Cantidad de hechos obtenidos para la nueva colección: {}", hechos.size());
        coleccion.popularConHechosQueCumplenCriteriosDePertenencia(hechos);
        log.info("Criterios de pertenencia aplicados: {}", coleccion.getCriteriosDePertenencia());
        log.info("Cantidad de hechos que cumplen criterios de pertenencia: {}", coleccion.getHechos().size());
        coleccion = this.coleccionRepository.save(coleccion); // --> "List<Hecho> hecho" de Coleccion no está anotado como Cascade
        return ColeccionMapper.toDTO(coleccion);
    }

    @Transactional
    public Mono<Integer> actualizarColecciones() {
        // TODO: chequear que actualice qué hechos le pertenece a la colección.
        return Mono.fromCallable(coleccionRepository::findAll)
                .publishOn(Schedulers.boundedElastic())
                .flatMap(lista -> {
                    if (lista.isEmpty()) {
                        return Mono.error(new NoColeccionesException());
                    }
                    return this.refrescarHechosDeLasColecciones(lista)
                            .thenReturn(lista.size());
                });
    }


    //------------------------------------------------------------
    @Override
    @Transactional
    public ColeccionOutputDTO obtenerColeccion(String handle, Integer limiteHechosMuestra) {
        try {
            long inicio = System.currentTimeMillis();
            Coleccion coleccion = this.coleccionRepository.findByHandleAndEliminado(handle, false);
            if (coleccion == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Colección no encontrada con handle=" + handle);
            }

//            this.refrescarHechosDeColeccion(coleccion); // la actualización se hace por cronjob --> acá no es necesario

            ColeccionOutputDTO dtoSalida = ColeccionMapper.toDTO(coleccion);
            // se podrían traer hechos de coleccion con coleccion.getHechos() --> recordemos que es lazy y que nos traería todos los hechos --> podemos usar el repo para traer solo la cantidad exacta que queremos, ahorrando recursos
            List<Hecho> hechosDeMuestreo = hechoRepository.findHechosDeColeccion(dtoSalida.getHandle(), Pageable.ofSize(limiteHechosMuestra));
            dtoSalida.setHechos(hechosDeMuestreo.stream().map(hecho -> HechosMapper.toDTO(hecho, coleccion.getAlgoritmoDeConsenso())).toList());
            long tiempoFinal = System.currentTimeMillis();
            log.info("tiempo total: {}", tiempoFinal - inicio);
            return dtoSalida;

        } catch (Exception e) {
            throw new RuntimeException();
        }
    }

    //------------------------------------------------------------
    //
    @Transactional
    protected Mono<Void> refrescarHechosDeLasColecciones(Iterable<Coleccion> colecciones) { // Iterable funciona para List<> y Page<>
        return Flux.fromIterable(colecciones)
                .parallel()
                .map(coleccion -> {
                    this.refrescarHechosDeColeccion(coleccion);
                    return Mono.empty();
                }).then();
    }

    @Transactional
    protected void refrescarHechosDeColeccion(Coleccion coleccion) {
        long tiempoInicio = System.currentTimeMillis();
        List<Hecho> hechos = this.hechoService.obtenerHechosAsociadosCon(coleccion.getFuentes()); // esta función ya se encarga de traer proxy en tiempo real y los otros de la BD
        long tiempoFinal = System.currentTimeMillis();
        coleccion.popularConHechosQueCumplenCriteriosDePertenencia(hechos); // --> la aplicación del criterio de pertenencia es manual

        log.info("Tiempo que tarda obtenerHechosAsociadosCon: {} ms", tiempoFinal - tiempoInicio);
        log.info("\u001B[32mColección con handle={} fue actualizada con éxito !\u001B[0m", coleccion.getHandle());
    }

    //------------------------------------------------------------
    @Override
    public Mono<Void> eliminarColeccion(String handle) {
        Coleccion coleccion = this.coleccionRepository.findByHandleAndEliminado(handle, false);
        coleccion.setEliminado(true);

        return Mono.fromCallable(() -> this.coleccionRepository.save(coleccion))
                .subscribeOn(Schedulers.boundedElastic()).then();
    }

    //---------------------------------------------------------------------------------
    @Override
    @Transactional
    public ColeccionOutputDTO modificarColeccion(ColeccionInputDTO dto, String handle) {
        Coleccion coleccion = this.coleccionRepository.findByHandleAndEliminado(handle, false);

        String titulo = dto.getTitulo();
        String descripcion = dto.getDescripcion();
        List<Fuente> fuentesAsociadas = dto.getFuentesAsociadas();
        EnumAlgoritmoConsenso algoritmo = dto.getAlgoritmoDeConsenso();

        if (titulo != null) coleccion.setTitulo(titulo);
        if (descripcion != null) coleccion.setDescripcion(descripcion);
        if (fuentesAsociadas != null && !fuentesAsociadas.isEmpty()) coleccion.setFuentes(fuentesAsociadas);
        if (algoritmo != null) coleccion.setAlgoritmoDeConsenso(algoritmo);

        this.refrescarHechosDeColeccion(coleccion);

        return ColeccionMapper.toDTO(this.coleccionRepository.save(coleccion));
    }

    //------------------------------------------------------------
    @Override
    @Transactional
    // nota para mi yo del futuro --> no hace falta que todos los métodos sean reactivos --> no seas psicópata
    public PaginadaOutputDTO<ColeccionOutputDTO> obtenerColecciones(Pageable pageable, Integer limiteHechosMuestra) {
        Page<Coleccion> paginaColecciones = this.coleccionRepository.findByEliminado(false, pageable);

        return PaginadaOutputDTO.fromPage(paginaColecciones
                .map(ColeccionMapper::toDTO)
                .map(dto -> {
                    List<Hecho> hechosDeMuestreo = hechoRepository.findHechosDeColeccion(dto.getHandle(), Pageable.ofSize(limiteHechosMuestra));
                    System.out.println("Tamaño de lista de Hechos de muestreo: " + hechosDeMuestreo.size());
                    dto.setHechos(hechosDeMuestreo.stream().map(hecho -> HechosMapper.toDTO(hecho, dto.getAlgoritmoDeConsenso())).toList());
                    return dto;
                })
        );
    }

    //---------------------------------------------------------------------------------
//    public void refrescarColecciones(){
//        List<Fuente> fuentesActualizables = List.of(Fuente.ESTATICA, Fuente.DINAMICA);
//
//        List<Hecho> hechosActualizados = new ArrayList<>();
//        fuentesActualizables.forEach(f -> hechosActualizados.addAll(hechoService.traerDeFuente(f)));
//
//        this.coleccionRepo.findAll()
//                .forEach(c -> {
//                    c.agregarHechosQuePertenezcan(hechosActualizados);
//                    this.coleccionRepo.save(c);
//                });
//    }

    //---------------------------------------------------------------------------------
    @Override
    @Transactional
    public Flux<HechoOutputDTO> obtenerHechosEnColeccion(String handle, Pageable pageable, CriteriosDTO filtro, Boolean navegacion_curada) {
        Specification<Hecho> spec = CriteriosMapper.toHechoSpec(filtro);

        return Mono.fromCallable(() -> this.coleccionRepository.findByHandleAndEliminado(handle,false))
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Colección no encontrada con handle=" + handle)))
                .map(coleccion -> {
                    log.info("Filtro de búsqueda: {}", ColeccionMapper.toCriteriosEntityList(filtro));
                    List<Hecho> hechos = this.hechoService.obtenerHechosDeColeccionConFiltro(handle, spec, pageable);
                    if (navegacion_curada) {
                        EnumAlgoritmoConsenso algoritmo = coleccion.getAlgoritmoDeConsenso();
                        if (algoritmo != null) {
                            log.info("Aplicando navegación curada con algoritmo de consenso: {}", algoritmo);
                            hechos = hechos.stream().filter(hecho -> hecho.estaConsensudadoPor(algoritmo)).toList();
                            log.info("Cantidad de hechos consensuados [por algoritmo {}]: {}", algoritmo.toString(), hechos.size());
                        }
                    }

                    return hechos.stream().map(hecho -> HechosMapper.toDTO(hecho, coleccion.getAlgoritmoDeConsenso()));
                })
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromStream);
    }
}

//---------------------------------------------------------------------------------
//    @Override
//    @Transactional
//    public List<HechoOutputDTO> filtrar(String handle, List<CriteriosDTO> filtros) {
//
//        List<Hecho> hechos = coleccionRepository.findById(handle)
//                .map(Coleccion::getHechos)
//                .orElse(List.of());
//
//        if (hechos.isEmpty()) return List.of();
//
//        List<Criterio> filtrosA = new ArrayList<>();
//        for (CriteriosDTO criterio : filtros) {
//            String nombreFiltro = criterio.getCriterioDePertenencia();
//            switch (nombreFiltro) {
//                case "DATASET": {
//                    CriterioXDataset criterioDataset = new CriterioXDataset();
//                    criterioDataset.setNombreDataset(criterio.getDataset());
//                    filtrosA.add(criterioDataset);
//                    break;
//                }
//                case "CONTRIBUYENTE": {
//                    CriterioXContribuyente criterioContribuyente = new CriterioXContribuyente();
//                    criterioContribuyente.setUsuario(criterio.getUsuario());
//                    filtrosA.add(criterioContribuyente);
//                    break;
//                }
//                case "TITULO": {
//                    CriterioXTitulo filtroTitulo = new CriterioXTitulo();
//                    filtroTitulo.setTitulo(criterio.getTitulo());
//                    filtrosA.add(filtroTitulo);
//                    break;
//                }
//                case "FECHASUCESODESDE": {
//                    CriterioXFechaSucesoDesde criterio = new CriterioXFechaSucesoDesde();
//                    criterio.setFechaDesde(criterio.getFechaSucesoDesde());
//                    filtrosA.add(criterio);
//                    break;
//                }
//                case "FECHASUCESOHASTA": {
//                    CriterioXFechaSucesoHasta criterio = new CriterioXFechaSucesoHasta();
//                    criterio.setFechaHasta(criterio.getFechaSucesoHasta());
//                    filtrosA.add(criterio);
//                    break;
//                }
//                case "FECHACARGADESDE": {
//                    CriterioXFechaCargaDesde criterio = new CriterioXFechaCargaDesde();
//                    criterio.setFechaDesde(criterio.getFechaCargaDesde());
//                    filtrosA.add(criterio);
//                    break;
//                }
//                case "FECHACARGAHASTA": {
//                    CriterioXFechaCargaHasta criterio = new CriterioXFechaCargaHasta();
//                    criterio.setFechaHasta(criterio.getFechaCargaHasta());
//                    filtrosA.add(criterio);
//                    break;
//                }
//                case "CATEGORIA": {
//                    CriterioXCategoria filtroCategoria = new CriterioXCategoria();
//                    filtroCategoria.setCategoria(criterio.getCategoria());
//                    filtrosA.add(filtroCategoria);
//                    break;
//                }
//                case "MULTIMEDIA": {
//                    filtrosA.add(new CriterioXMultimedia());
//                    break;
//                }
//                case "DESCRIPCION": {
//                    CriterioXDescripcion criterioDescripcion = new CriterioXDescripcion();
//                    criterioDescripcion.setDescripcion(criterio.getDescripcion());
//                    filtrosA.add(criterioDescripcion);
//                    break;
//                }
//                default:
//                    break;
//            }
//        }
//
//        List<Hecho> hechosFiltrados = hechos.stream()
//                .filter(h -> filtrosA.isEmpty() || filtrosA.stream()
//                        .anyMatch(f -> f.cumple(h)))
//                .toList();
//
//        return hechosFiltrados.stream().map(HechosMapper::toDTO).toList();
//    }

/// CÓDIGO VIEJO ///
//    public ObtencionColeccionOutputDTO modificarfuenteDeColeccion(String handle, String fuente, Boolean eliminar){
//        Coleccion coleccion = this.coleccionRepo.findColeccionByHandle(handle);
//        if(!eliminar){
//            coleccion.getFuentes().add(Fuente.valueOf(fuente));
//            return guardarFuenteModificada(coleccion);
//
//        }
//        coleccion.getFuentes().remove(Fuente.valueOf(fuente));
//        return guardarFuenteModificada(coleccion);
//
//    }
//    public ObtencionColeccionOutputDTO guardarFuenteModificada(Coleccion coleccion){
//        List<Hecho> hechos = this.hechoService.findByEliminado(false);
//        coleccion.agregarHechosQuePertenezcan(hechos);
//        Coleccion coleccionFinal = this.coleccionRepo.save(coleccion);
//        return this.dtoColeccion(coleccionFinal);
//    }

//API PUBLICA
//    ModoNavegacion modoNavegacion;
//
//    //navegacion curada o irrestricta segun el modo de navegacion
//    public List<HechoOutputDTO> navegarSegunModo(Coleccion coleccion)
//    {
//        return this.modoNavegacion.navegarHechos(coleccion);
//    }
//
//
//    public List<ColeccionOutputDTO> filtrarHechos(FiltroHechos filtro)
//    {
//        List<ColeccionOutputDTO> coleccionesFiltradas = new ArrayList<>();
//        for(Coleccion col: this.coleccionRepo.findAll())
//        {
//            List<Hecho> hechosFiltrados = col.getHechos().stream().filter(hecho -> this.cumpleFiltro(filtro, hecho)).toList();
//            ColeccionOutputDTO colResponse = new ColeccionOutputDTO();
//            colResponse.setHandle(col.getHandle());
//            colResponse.setNombre(col.getNombre());
//            colResponse.setDescripcion(col.getDescripcion());
//            colResponse.setFuentesOrigen(col.getFuentes());
//            colResponse.setHechos(hechosFiltrados);
//            colResponse.setFiltros(col.getCriterios());
//            coleccionesFiltradas.add(colResponse);
//        }
//        return coleccionesFiltradas;
//    }
//
//    private boolean cumpleFiltro(FiltroHechos filtro, Hecho h) {
//
//        //agrego filtros
//        List<CriterioDePertenencia> filtros = new ArrayList<>();
//        filtros.add(new CriterioPorCategoria(filtro.getCategoria()));
//        filtros.add(new CriterioPorTitulo(h.getTitulo()));
//        filtros.add(new CriterioPorFecha(filtro.getFecha_acontecimiento_desde(),filtro.getFecha_acontecimiento_hasta()));
//
//        //evaluo si el hecho pasa los filtros
//        return filtros.stream().allMatch(f -> f.cumpleFiltro(h));
//    }