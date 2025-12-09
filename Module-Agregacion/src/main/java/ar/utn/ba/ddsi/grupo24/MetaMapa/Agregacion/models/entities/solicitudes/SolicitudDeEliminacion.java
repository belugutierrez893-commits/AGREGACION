package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.solicitudes;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Entity
@DiscriminatorValue("ELIMINACION")
public class SolicitudDeEliminacion extends Solicitud {
    @Column(name = "mensaje_justificativo", columnDefinition = "TEXT")
    private String mensajeJustificativo;

    public SolicitudDeEliminacion(String descripcion, Hecho hechoReportado, Long usuario_responsable_id) {
        super(hechoReportado, usuario_responsable_id);
        this.mensajeJustificativo = descripcion;
    }
}
