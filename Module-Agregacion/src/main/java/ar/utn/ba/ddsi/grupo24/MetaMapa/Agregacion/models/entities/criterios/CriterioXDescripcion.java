package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.criterios;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

@Getter
@Setter
@Entity
@DiscriminatorValue("DESCRIPCION")
@NoArgsConstructor
public class CriterioXDescripcion extends Criterio {
    private String descripcion;

    public CriterioXDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public Boolean cumple(Hecho h) {
        return Objects.equals(h.getDescripcion(), this.descripcion);
    }

    @Override
    public Specification<Hecho> toSpec() {
        if (descripcion == null) return null;
        return (root, query, cb) ->
                cb.equal(
                        root.get("descripcion"), // TODO: con metamodelo JPA se puede cuidar la integridad de referencia
                        descripcion);
    }
}
