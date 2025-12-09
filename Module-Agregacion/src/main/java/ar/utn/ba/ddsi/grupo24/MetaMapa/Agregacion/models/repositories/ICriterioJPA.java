package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.criterios.Criterio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICriterioJPA extends JpaRepository<Criterio, Long> {

}
