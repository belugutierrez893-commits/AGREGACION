package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.solicitudes.SolicitudDeEliminacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ISolicitudEliminacionRepositoryJPA extends JpaRepository<SolicitudDeEliminacion,Long> {

}
