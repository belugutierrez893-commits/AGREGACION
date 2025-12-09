package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.criterios;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.jpa.domain.Specification;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Table(name = "criterios") //filtros
@DiscriminatorColumn(name = "tipo")
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "criteriosDePertenencia"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = CriterioXTitulo.class, name = "titulo"),
        @JsonSubTypes.Type(value = CriterioXCategoria.class, name = "categoria"),
        @JsonSubTypes.Type(value = CriterioXFechaSucesoDesde.class, name = "fechaSucesoDesde"),
        @JsonSubTypes.Type(value = CriterioXFechaSucesoHasta.class, name = "fechaSucesoHasta"),
        @JsonSubTypes.Type(value = CriterioXFechaCargaDesde.class, name = "fechaCargaDesde"),
        @JsonSubTypes.Type(value = CriterioXFechaCargaHasta.class, name = "fechaCargaHasta"),
        //  @JsonSubTypes.Type(value = CriterioXMultimedia.class, name = "multimedia")
})
@SuperBuilder
@NoArgsConstructor
public abstract class Criterio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public abstract Boolean cumple(Hecho h);

    public abstract Specification<Hecho> toSpec();
}
