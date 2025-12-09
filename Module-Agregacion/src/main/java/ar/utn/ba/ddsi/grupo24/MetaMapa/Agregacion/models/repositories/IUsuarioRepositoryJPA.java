package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUsuarioRepositoryJPA extends JpaRepository<Usuario,Long> {
}
