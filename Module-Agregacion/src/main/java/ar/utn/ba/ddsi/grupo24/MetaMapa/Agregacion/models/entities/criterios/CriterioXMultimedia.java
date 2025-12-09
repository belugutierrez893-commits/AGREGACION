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

@Getter
@Setter
@Entity
@DiscriminatorValue("MULTIMEDIA")
@NoArgsConstructor
public class CriterioXMultimedia extends Criterio {
    private Boolean esMultimedia;

    public CriterioXMultimedia(Boolean esMultimedia) {
        this.esMultimedia = esMultimedia;
    }

    public Boolean cumple(Hecho h) {
        return h.getMultimedias().isEmpty() && esMultimedia;
    }

    @Override
    public Specification<Hecho> toSpec() {
        if (esMultimedia == null) return null;
        return (root, query, cb) ->
                esMultimedia ?
                        cb.isEmpty(root.get("multimedias"))
                        : cb.isNotEmpty(root.get("multimedias"));
    }
}
