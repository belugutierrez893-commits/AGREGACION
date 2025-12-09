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

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@DiscriminatorValue("FECHASUCESODESDE")
@NoArgsConstructor
public class CriterioXFechaSucesoDesde extends Criterio {

    private LocalDateTime fechaDesde;

    public CriterioXFechaSucesoDesde(LocalDateTime fechaDesde) {
        this.fechaDesde = fechaDesde;
    }

    @Override
    public Boolean cumple(Hecho h) {
        return this.fechaDesde.isBefore(h.getFechaSuceso());
    }

    @Override
    public Specification<Hecho> toSpec() {
        if (fechaDesde == null) return null;

        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.get("fechaSuceso"), fechaDesde);
    }
}
