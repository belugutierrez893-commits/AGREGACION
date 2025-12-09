package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories.projections.HechoView;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface IHechoRepositoryJPA extends JpaRepository<Hecho, Long>, JpaSpecificationExecutor<Hecho> {
    List<Hecho> findByEliminado(Boolean eliminado); // TODO: hay q reemplazarlo luego

    Hecho findFirstByEliminadoAndId(Boolean eliminado, Long id);

    @Query("SELECT h.idExterno FROM Hecho h WHERE h.idExterno IN :ids")
    List<Long> findExistingIdsExternos(@Param("ids") List<Long> ids);

    @Query("SELECT h FROM Coleccion c JOIN c.hechos h WHERE c.handle = :handle")
    List<Hecho> findHechosDeColeccion(@Param("handle") String handle, Pageable pageable, Specification<Hecho> spec);

    @Query("SELECT h FROM Coleccion c JOIN c.hechos h WHERE c.handle = :handle")
    List<Hecho> findHechosDeColeccion(@Param("handle") String handle, Pageable pageable);

    @Query("select h from Hecho h where h.fuente in :fuentes and h.eliminado=false")
    List<Hecho> findHechosByFuentes(@Param("fuentes") List<Fuente> fuentes);
    @Query("select h from Hecho h where h.fuente in :fuentes and h.eliminado=false")
    List<Hecho> findHechosByFuentes(@Param("fuentes") List<Fuente> fuentes, Pageable pageable, Specification<Hecho> spec);

    @Query("select h from Hecho h where h.eliminado = false")
    List<HechoView> findAllHechosReducidos();

    @Query("select h from Hecho h where h.fuente in :fuentes and h.eliminado = false")
    List<HechoView> findHechosReducidosByFuentes(@Param("fuentes") List<Fuente> fuentes);
}
