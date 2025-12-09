package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.solicitudes;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.EnumEstadoSolicitud;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/*CambioEstadoSolicitud es un ValueObject*/
@Getter
@NoArgsConstructor
@Entity @Table(name = "cambio_estado_solicitud") // queremos tener registro de todos los cambios para cumplir con atributo de calidad de trazabilidad
public class CambioEstadoSolicitud {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne // muchos cambios pueden conocer a una misma solicitud
    @JoinColumn(name = "solicitud_id", referencedColumnName = "id", nullable = false)
    private Solicitud solicitud;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_solicitud_nuevo")
    private EnumEstadoSolicitud estado_nuevo;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_solicitud_viejo")
    private EnumEstadoSolicitud estado_viejo;

    @Column(name = "fecha_cambio", nullable = false, updatable = false)
    private final LocalDateTime fechaCambio = LocalDateTime.now(); // se setea al momento de crear el cambio

    @Column(name = "usuario_responsable_id", nullable = false)
    private Long usuario_responsable_id;

    public CambioEstadoSolicitud(EnumEstadoSolicitud estado_nuevo, EnumEstadoSolicitud estado_viejo, Long usuario_responsable_id, Solicitud solicitud) {
        this.estado_nuevo = estado_nuevo;
        this.estado_viejo = estado_viejo;
        this.usuario_responsable_id = usuario_responsable_id;
        this.solicitud = solicitud;
    }
}
