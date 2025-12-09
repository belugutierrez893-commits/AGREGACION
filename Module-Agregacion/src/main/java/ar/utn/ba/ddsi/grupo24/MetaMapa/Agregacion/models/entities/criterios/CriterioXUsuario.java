package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.criterios;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

@Getter
@Setter
@Entity
@DiscriminatorValue("CONTRIBUYENTE")
@NoArgsConstructor
public class CriterioXUsuario extends Criterio {
    private String usuarioId;

    public CriterioXUsuario(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    @Override
    public Boolean cumple(Hecho h) {
        return Objects.equals(h.getId_usuarioOrigen(), this.usuarioId);
    }

    @Override
    public Specification<Hecho> toSpec() {
        if (usuarioId == null) return null;
        return (root, query, cb) ->
                cb.equal(
                        root.get("id_usuarioOrigen"), // TODO: con metamodelo JPA se puede cuidar la integridad de referencia
                        usuarioId);
    }
}