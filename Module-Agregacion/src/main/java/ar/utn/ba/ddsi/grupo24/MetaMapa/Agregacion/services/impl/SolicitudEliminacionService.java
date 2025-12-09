package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.clients.FuentesGeneralClient;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.clients.IFuenteClient;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.SolicitudesDeEliminacionMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.ModificacionSolicitudInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.SolicitudEliminacionInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.SolicitudDeEliminacionOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.exceptions.NoSolicitudesException;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.exceptions.SolicitudRechazadaPreviamenteException;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.*;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.solicitudes.Solicitud;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.solicitudes.SolicitudDeEliminacion;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories.ISolicitudEliminacionRepositoryJPA;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.IDetectorDeSpam;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.IHechoService;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services.ISolicitudEliminacionService;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SolicitudEliminacionService implements ISolicitudEliminacionService {

    public final ISolicitudEliminacionRepositoryJPA solicitudRepo;
    private final IDetectorDeSpam detector;
    private final IHechoService hechoService;

    private final FuentesGeneralClient fuentesClient;

    private static final Logger logger = LoggerFactory.getLogger(SolicitudEliminacionService.class);


    public List<SolicitudDeEliminacionOutputDTO> obtenerTodasSolicitudesEliminacion() {
        return solicitudRepo.findAll().stream().map(SolicitudesDeEliminacionMapper::toDTO).toList();
    }

    private SolicitudDeEliminacion buscarSolicitudEliminacion(Long id) {
        return solicitudRepo
                .findById(id)
                .orElseThrow(NoSolicitudesException::new);
    }

    private SolicitudDeEliminacion aceptarSolicitudEliminacion(long id, long idUsuarioResponsable){
        SolicitudDeEliminacion solicitud = this.buscarSolicitudEliminacion(id);
        if (solicitud == null) throw new NoSolicitudesException();
        if (solicitud.getEstado().equals(EnumEstadoSolicitud.RECHAZADA)) throw new SolicitudRechazadaPreviamenteException();

        Fuente tipoFuente = solicitud.getHechoReportado().getFuente();
        IFuenteClient fuenteClient = this.fuentesClient.getClient(tipoFuente);

        // enviamos la petición al módulo fuente correspondiente y "eliminamos" localmente
        fuenteClient.enviarPeticionEliminacion(solicitud)
                .doOnSuccess(v -> {logger.info("Petición enviada exitosamente a la fuente");})
                .doOnError(e -> {logger.error("Hubo un error al momento de enviar la solicitud de eliminación", e);})
                .subscribe();
        this.hechoService.eliminarHecho(solicitud.getHechoReportado())
                .subscribe();

        solicitud.cambiarEstado(EnumEstadoSolicitud.ACEPTADA, idUsuarioResponsable);
        this.solicitudRepo.save(solicitud);
        return solicitud;
    }
    private SolicitudDeEliminacion denegarSolicitudEliminacion(long id, long idUsuarioResponsable) {
        SolicitudDeEliminacion solicitud = this.buscarSolicitudEliminacion(id);
        if (solicitud == null) throw new NoSolicitudesException();
        solicitud.cambiarEstado(EnumEstadoSolicitud.RECHAZADA, idUsuarioResponsable);              // cambiamos el estado de la solicitud (no se elimina, queremos conservarlo)
        this.solicitudRepo.save(solicitud);
        return solicitud;
    }


    @Override
    public SolicitudDeEliminacionOutputDTO crearSolicitudDeEliminacion(SolicitudEliminacionInputDTO dto, Long usuarioResponsableId) {

        Hecho hechoReportado = this.hechoService
                .findById(dto.getIdHechoReportado())
                .orElseThrow();

        SolicitudDeEliminacion soli = new SolicitudDeEliminacion(dto.getDescripcion(), hechoReportado, dto.getIdUsuario());

        // automáticamente rechazamos las solicitudes spam
        if (detector.esSpam(soli.getMensajeJustificativo())) {
            soli.cambiarEstado(EnumEstadoSolicitud.RECHAZADA, usuarioResponsableId); // TODO: ¿¿¿ dejamos responsable=null si es rechazado por ser spam ???
        }
        solicitudRepo.save(soli);
        return SolicitudesDeEliminacionMapper.toDTO(soli);
    }

    public SolicitudDeEliminacionOutputDTO modificarSolicitudEliminacion(long id, ModificacionSolicitudInputDTO dto, Long usuarioResponsableId) {
        EnumEstadoSolicitud nuevoEstado = dto.getNuevoEstado();
        logger.info("Nuevo estado: {}", nuevoEstado);

        SolicitudDeEliminacion soli = switch (nuevoEstado) {
            case RECHAZADA -> this.denegarSolicitudEliminacion(id, usuarioResponsableId);
            case ACEPTADA -> this.aceptarSolicitudEliminacion(id, usuarioResponsableId);
            default -> throw new IllegalArgumentException("Estado no valido");
        };
        return SolicitudesDeEliminacionMapper.toDTO(soli);

    }


}
