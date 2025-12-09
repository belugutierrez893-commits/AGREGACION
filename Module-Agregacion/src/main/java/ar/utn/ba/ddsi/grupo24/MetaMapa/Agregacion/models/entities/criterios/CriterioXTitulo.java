
package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.criterios;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

@Getter
@Setter
@Entity
@DiscriminatorValue("TITULO")
@NoArgsConstructor
public class CriterioXTitulo extends Criterio {
    private String titulo;

    public CriterioXTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public Boolean cumple(Hecho h) {
        return Objects.equals(h.getTitulo(), this.titulo);
    }

    @Override
    public Specification<Hecho> toSpec() {
        if (titulo == null) return null;
        return (root, query, cb) ->
                cb.equal(
                        root.get("titulo"), // TODO: con metamodelo JPA se puede cuidar la integridad de referencia
                        titulo);
    }
}