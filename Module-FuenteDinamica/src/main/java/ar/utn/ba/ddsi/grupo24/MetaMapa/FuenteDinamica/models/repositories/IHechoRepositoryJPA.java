package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.models.repositories;


import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.models.entities.Hecho;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IHechoRepositoryJPA extends JpaRepository<Hecho, Long> {
    List<Hecho> findAllByEliminado(Boolean eliminado);

    Optional<Hecho> findByIdAndEliminado(Long id, Boolean eliminado);
}
