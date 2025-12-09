package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.repositories;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.repositories.projections.HechoView;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

import java.util.List;

@Repository
public interface IHechosRepositoryJPA extends JpaRepository<Hecho, Long> {
//    Page<Hecho> findAllByEliminado(Boolean eliminado, Pageable pageable);
    @Transactional
    List<Hecho> findAllByEliminado(Boolean eliminado);
    Hecho findByIdAndEliminado(Long id, Boolean eliminado);

    @Query("SELECT h FROM Hecho h")
    List<HechoView> findAllHechosReducidos();

}
