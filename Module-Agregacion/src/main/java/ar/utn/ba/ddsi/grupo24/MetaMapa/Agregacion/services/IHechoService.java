package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.HechoOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

public interface IHechoService {
    public Optional<Hecho> findById(Long id);
    public List<Hecho> obtenerTodosLosHechos(Specification<Hecho> filtro, Pageable pageable);
    public List<Hecho> obtenerTodosLosHechos();
    public List<Hecho> obtenerHechosAsociadosCon(List<Fuente> fuentes, Specification<Hecho> filtro, Pageable pageable);
    public List<Hecho> obtenerHechosAsociadosCon(List<Fuente> fuentes);
    public Mono<Hecho> eliminarHecho(Hecho hecho);

    public Flux<Hecho> getHechosDesdeClientes(List<Fuente> fuentes);

    public Mono<Integer> actualizarHechosAsociadosCon(List<Fuente> fuentes);

    Mono<Void> actualizarHechosDeEstaticaYDinamica();

    public List<Hecho> obtenerHechosDeColeccionConFiltro(String handleColeccion, Specification<Hecho> spec, Pageable pageable);

    //chequear
    public HechoOutputDTO modificarHecho(Long id, HechoOutputDTO dto);


//    public List<Hecho> findByEliminado(boolean eliminado);
//    public Mono<Void> actualizarHechosAsociadosCon(Fuente... fuentes);

}
