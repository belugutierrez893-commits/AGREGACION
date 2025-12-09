package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.repositories;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities.HechoEliminado;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities.OrigenAPI;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IHechosEliminadosRepositoryJPA extends JpaRepository<HechoEliminado, Long> {
    boolean existsHechoEliminadoByIdAPIAndOrigenAPI(Long idAPI, OrigenAPI origenAPI);
}
