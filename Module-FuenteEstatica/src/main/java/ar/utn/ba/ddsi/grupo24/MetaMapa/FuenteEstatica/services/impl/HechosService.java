package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.dtos.HechoDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.dtos.HechoMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.dtos.PaginadaDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.repositories.IHechosRepositoryJPA;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.IFuentesService;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.IHechosService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;


import java.io.IOException;
import java.util.List;

@Slf4j
@Service
public class HechosService implements IHechosService {

    private final IFuentesService fuentesService;
    private final IHechosRepositoryJPA hechosRepository;

    public HechosService(FuentesService fuentesService, IHechosRepositoryJPA hechosRepository) {
        this.fuentesService = fuentesService;
        this.hechosRepository = hechosRepository;
    }

    @Override
    public Flux<HechoDTO> obtenerTodosLosHechos(Pageable pageable) throws IOException {
        return Mono.fromCallable(() -> hechosRepository
                .findAllByEliminado(false).stream().map(HechoMapper::toHechoDTO))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromStream);
//        return HechoMapper.toHechosPaginadaDTO(page);
//        return page.get().map(HechoMapper::toHechoDTO).toList();
    }

    @Override
    public HechoDTO obtenerPorId(Long id) throws IOException {
        Hecho hecho = this.hechosRepository
                .findByIdAndEliminado(id, false);
        return HechoMapper.toHechoDTO(hecho); // toDTO controla si es null o no
    }

    @Override
    public Mono<Void> eliminarPorId(Long id) {
        return Mono.fromCallable(() -> this.hechosRepository.findByIdAndEliminado(id, false))
                .subscribeOn(Schedulers.boundedElastic())
                .doOnNext(hechoActualizar -> {
                    if (hechoActualizar == null) {
                        throw new RuntimeException("No se encontró el hecho a eliminar con id=" + id);
                    }
                    hechoActualizar.setEliminado(true);
                    this.hechosRepository.save(hechoActualizar);
                })
                .then();
    }

    public Boolean refrescarListaHechos() throws IOException {
        try {
            List<Hecho> listaHechos = this.fuentesService.extraerHechosDeLasFuentes().collectList().block(); // TODO: Chequear si cambio realmente la lista. Si no, en lugar de traer la lista, hacer un aviso.
            if (listaHechos == null) {
                return false;
            }

            this.hechosRepository.saveAll(listaHechos);
            log.info("Lista de hechos actualizada exitosamente!");

        } catch (IOException e) {
//            throw new RuntimeException(e);
            log.error("Error al intentar refrescar la lista de hechos: ", e);
        }
        return true;
    }

//    @Override
//    public void eliminarPorId(Long id) throws IOException {
//          // Por qué me lo borraste?  uwun't
//    }

}
