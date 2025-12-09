package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.repositories;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.models.domain.Estadistica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEstadisticasRepositoryJPA extends JpaRepository<Estadistica, Long> {
}
