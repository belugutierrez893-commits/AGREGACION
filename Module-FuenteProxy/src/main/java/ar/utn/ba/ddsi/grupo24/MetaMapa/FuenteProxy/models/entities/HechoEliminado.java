package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.AbstractPersistable;
import org.springframework.lang.Nullable;

@Builder
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name="hechos_eliminados")
public class HechoEliminado {

    @Id
    @GeneratedValue
    @Column(name="id")
    private Long id;

    @Column(name="id_api")
    private Long idAPI;

    @Enumerated(EnumType.STRING)
    @Column(name="origen_api")
    private OrigenAPI origenAPI;

    // hechos habilitados >>> hechos deshabilitados
    // entonces nos conviene solamente persistir los hechos deshabilitados
    // y cuando consultemos si un hecho está eliminado, buscamos en esta tabla
}
