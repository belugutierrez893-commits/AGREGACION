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
@DiscriminatorValue("DATASET")
@NoArgsConstructor
public class CriterioXDataset extends Criterio {
    private String nombreDataset;

    public CriterioXDataset(String nombreDataset) {
        this.nombreDataset = nombreDataset;
    }

    @Override
    public Boolean cumple(Hecho h) {
        return Objects.equals(h.getOrigen(), this.nombreDataset);
    }

    @Override
    public Specification<Hecho> toSpec() {
        if (nombreDataset == null) return null;
        return (root, query, cb) ->
                cb.equal(
                        root.get("origen"), // TODO: con metamodelo JPA se puede cuidar la integridad de referencia
                        nombreDataset);
    }

}