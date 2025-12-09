package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.solicitudes;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter @Getter
@NoArgsConstructor
@Entity
@DiscriminatorValue("EDICION")
public class SolicitudDeEdicion extends Solicitud {

}
