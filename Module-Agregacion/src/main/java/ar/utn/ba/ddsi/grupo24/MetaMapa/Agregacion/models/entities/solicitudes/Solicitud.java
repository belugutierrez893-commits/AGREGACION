package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.solicitudes;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.EnumEstadoSolicitud;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Setter @Getter
@NoArgsConstructor
@Entity @Table(name = "solicitud")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo")
public abstract class Solicitud {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "hecho_reportado_id", referencedColumnName = "id")
    private Hecho hechoReportado;

    @Column(name = "usuario_responsable_id", nullable = false)
    private Long usuario_responsable_id;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_solicitud")
    private EnumEstadoSolicitud estado;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @OneToMany(mappedBy = "solicitud")
    private List<CambioEstadoSolicitud> historialCambiosDeEstado;

    public Solicitud(Hecho hechoReportado, Long usuario_responsable_id) {
        this.hechoReportado = hechoReportado;
        this.usuario_responsable_id = usuario_responsable_id;
        this.estado = EnumEstadoSolicitud.PENDIENTE;
        this.fechaCreacion = LocalDateTime.now();
        this.historialCambiosDeEstado = new ArrayList<>();
    }

    public CambioEstadoSolicitud cambiarEstado(EnumEstadoSolicitud nuevoEstado, Long usuario_responsable_id) {
        CambioEstadoSolicitud cambio = new CambioEstadoSolicitud(nuevoEstado, this.estado, usuario_responsable_id, this); // retorna el cambio realizado
        this.estado = nuevoEstado;
        this.historialCambiosDeEstado.add(cambio);
        return cambio;
    }
}
