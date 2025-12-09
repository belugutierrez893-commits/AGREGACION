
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

@Setter
@Getter
@Entity
@DiscriminatorValue("CATEGORIA")
@NoArgsConstructor
public class CriterioXCategoria extends Criterio {
    private String categoria;

    public CriterioXCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public Boolean cumple(Hecho h) {
        return Objects.equals(h.getCategoria().getNombre(), this.categoria);
    }

    @Override
    public Specification<Hecho> toSpec() {
        if (categoria == null) return null;
        return (root, query, cb) ->
                cb.equal(
                        root.get("categoria"), // TODO: con metamodelo JPA se puede cuidar la integridad de referencia
                        categoria);
    }
}