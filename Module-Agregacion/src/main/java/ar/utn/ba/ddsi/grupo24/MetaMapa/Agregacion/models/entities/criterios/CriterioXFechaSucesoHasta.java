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
@DiscriminatorValue("FECHASUCESOHASTA")
@NoArgsConstructor
public class CriterioXFechaSucesoHasta extends Criterio {

    private LocalDateTime fechaHasta;

    public CriterioXFechaSucesoHasta(LocalDateTime fechaHasta) {
        this.fechaHasta = fechaHasta;
    }

    @Override
    public Boolean cumple(Hecho h) {
        return this.fechaHasta.isAfter(h.getFechaSuceso());
    }

    @Override
    public Specification<Hecho> toSpec() {
        if (fechaHasta == null) return null;

        return (root, query, cb) ->
                cb.lessThanOrEqualTo(root.get("fechaSuceso"), fechaHasta);
    }
}
