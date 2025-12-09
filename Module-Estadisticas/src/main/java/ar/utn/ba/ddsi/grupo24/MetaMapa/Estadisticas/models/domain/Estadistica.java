package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.models.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.jpa.domain.AbstractAuditable;
import org.springframework.stereotype.Service;

@Getter @Setter @NoArgsConstructor
@Entity @Table(name="estadisticas")
abstract public class Estadistica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;
    private String magnitud;
    private String unidadDeMedida;


}
