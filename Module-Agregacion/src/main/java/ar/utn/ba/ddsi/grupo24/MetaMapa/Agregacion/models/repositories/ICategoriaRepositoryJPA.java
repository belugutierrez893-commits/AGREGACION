package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICategoriaRepositoryJPA extends JpaRepository<Categoria, Long> {
    Categoria findByNombre(String categoria);
}
