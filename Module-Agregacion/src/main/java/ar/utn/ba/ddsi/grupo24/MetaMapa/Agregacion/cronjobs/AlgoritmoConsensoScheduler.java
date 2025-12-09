package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.cronjobs;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso.AbsolutaAlgoritmoConsenso;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso.IAlgoritmoConsenso;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso.MayoriaSimpleAlgoritmoConsenso;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso.MultiplesMencionesAlgoritmoConsenso;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories.IHechoRepositoryJPA;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

//@Service
@Slf4j
@Component
public class AlgoritmoConsensoScheduler {

    private final IHechoRepositoryJPA hechosRepository;


    AlgoritmoConsensoScheduler(IHechoRepositoryJPA hechosRepository) {
        this.hechosRepository = hechosRepository;
    }

    // Ponele que el sistema tiene baja carga a las tres de la mañana de cada día.
    //@Scheduled(cron = "0 0 3 * * * ")
    @Scheduled(fixedRateString = "${scheduler.consenso.fixedRate}")
    public void actualizarConsensoDeHechos() {
        log.info("Iniciando algoritmos de consenso");
        List<IAlgoritmoConsenso> algoritmos = List.of(
                new AbsolutaAlgoritmoConsenso(),
                new MayoriaSimpleAlgoritmoConsenso(),
                new MultiplesMencionesAlgoritmoConsenso()
        );

        // Traer solo hechos no eliminados
        List<Hecho> todosLosHechos = this.hechosRepository.findByEliminado(false);

        todosLosHechos.forEach(Hecho::vaciarAlgoritmosConsensuados);

        algoritmos.forEach(a -> this.marcarLosHechosConsensuados(a, todosLosHechos));

        this.hechosRepository.saveAll(todosLosHechos);
    }

    private void marcarLosHechosConsensuados(IAlgoritmoConsenso algoritmo, List<Hecho> todosLosHechos) {
        todosLosHechos.forEach(hecho -> {
            if(algoritmo.estaConsensuado(hecho, todosLosHechos)) {
                hecho.agregarAlgoritmoQueLoConsensua(algoritmo.getEnumAlgoritmo());
            }
        });
    }
}
