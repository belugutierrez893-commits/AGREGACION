package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.schedulers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.services.EstadisticasService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EstadisticaScheduler {

    private final EstadisticasService estadisticaService;

    public EstadisticaScheduler(EstadisticasService estadisticaService) {
        this.estadisticaService = estadisticaService;
    }

    @Scheduled(cron = "${scheduler.cron}")
    public void actualizarColecciones() {
        this.estadisticaService.actualizarEstadisticas();
    }
}
