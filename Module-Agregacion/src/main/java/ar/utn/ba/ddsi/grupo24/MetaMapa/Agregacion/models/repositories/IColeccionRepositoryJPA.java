package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Coleccion;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface IColeccionRepositoryJPA extends JpaRepository<Coleccion, String> {
    Coleccion findByHandle(String handle);

    @Transactional
    @Query("SELECT c.fuentes FROM Coleccion c WHERE c.handle = :handle")
    List<Fuente> findFuentesDeLaColeccion(@Param("handle")String handle);

    @Transactional
    void deleteByHandle(String handle);

    Coleccion findByHandleAndEliminado(String handle, Boolean eliminado);

    Page<Coleccion> findByEliminado(Boolean eliminado, Pageable pageable);
}
