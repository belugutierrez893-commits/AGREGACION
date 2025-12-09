package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.clients.impl.FuenteDDSIClient.dtos.HechoDDSIInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.input.HechoMetaMapaInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.output.HechoProxyDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities.HechoEliminado;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.models.entities.OrigenAPI;
import lombok.experimental.UtilityClass;

import java.time.OffsetDateTime;
import java.util.List;

@UtilityClass
public class HechoMapper {

    public static HechoProxyDTO toHechoProxyDTO(HechoDDSIInputDTO dto) {
        return HechoProxyDTO.builder()
                .id_api(dto.id())
                .origenApiNombre(OrigenAPI.DDSI) // se aprovecha la sobrecarga de métodos para settear el enum correspondiente
                .titulo(dto.titulo())
                .descripcion(dto.descripcion())
                .categoria(dto.categoria())
                .multimedias(dto.path_multimedia() != null ? List.of(dto.path_multimedia()) : List.of()) // TODO: que es esto
                .longitud(dto.longitud())
                .latitud(dto.latitud())
                .created_at(OffsetDateTime.parse(dto.created_at()).toLocalDateTime())
                .id_UsuarioOrigen(null) // en este caso el usuario creador es anónimo
                .fecha_hecho(OffsetDateTime.parse(dto.fecha_hecho()).toLocalDateTime())
                .build();
    }

    public static HechoProxyDTO toHechoProxyDTO(HechoMetaMapaInputDTO dto) {
        return HechoProxyDTO.builder()
                .id_api(dto.id())
                .origenApiNombre(OrigenAPI.MetaMapa) // se aprovecha la sobrecarga de métodos para settear el enum correspondiente
                .titulo(dto.titulo())
                .descripcion(dto.descripcion())
                .categoria(dto.categoria())
                .multimedias(dto.multimedias()) // TODO: confirman ?????
                .longitud(dto.longitud())
                .latitud(dto.latitud())
                .created_at(OffsetDateTime.parse(dto.fechaCarga()).toLocalDateTime())
                .id_UsuarioOrigen(dto.idUsuario()) // en este caso el usuario creador es anónimo
                .fecha_hecho(OffsetDateTime.parse(dto.fechaAcontecimiento()).toLocalDateTime())
                .build();
    }

    public static HechoEliminado toHechoEliminado(HechoProxyDTO dto) {
        return HechoEliminado.builder()
                .idAPI(dto.getId_api())
                .origenAPI(dto.getOrigenApiNombre())
                .build();
    }

}
