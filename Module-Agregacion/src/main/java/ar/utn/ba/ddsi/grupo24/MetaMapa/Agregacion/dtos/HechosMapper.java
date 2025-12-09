package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.clientes.HechoInputClienteDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.clientes.proxy.HechoProxyInputClienteDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.clientes.proxy.UbicacionDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.HechoOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso.EnumAlgoritmoConsenso;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Categoria;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class HechosMapper {

    public Hecho toEntity(HechoInputClienteDTO dto) {


        return Hecho.builder()
                .idExterno(dto.getId())
                .titulo(dto.getTitulo())
                .descripcion(dto.getDescripcion())
                .categoria(dto.getCategoria() != null ? new Categoria(dto.getCategoria()) : null)
                .multimedias(dto.getMultimedias())
                .longitud(dto.getLongitud() != null ? dto.getLongitud() : null)
                .latitud(dto.getLatitud() != null ? dto.getLatitud() : null)
                .fechaSuceso(dto.getFecha_hecho() != null ? dto.getFecha_hecho() : null)
                .fechaCarga(dto.getCreated_at())
                .fechaModificacion(dto.getUpdated_at())
                .id_usuarioOrigen(dto.getId_usuarioOrigen())
                .origenApiNombre(dto.getOrigenApiNombre())
                .origen(dto.getOrigen())
                .fuente(dto.getFuente())
                .eliminado(false)
                .build();
    }

    public Hecho toEntity(HechoProxyInputClienteDTO dto) {
        return Hecho.builder()
                .idExterno(dto.getId_api()) // ---> en proxy el id externo es el id_api
                .origenApiNombre(dto.getOrigenApiNombre()) // --> junto al anterior forman una suerte de PK Compuesta
                .fuente(dto.getFuente())

                .titulo(dto.getTitulo())
                .descripcion(dto.getDescripcion())
                .categoria(dto.getCategoria() != null ? new Categoria(dto.getCategoria()) : null)
                .multimedias(dto.getMultimedias())
                .longitud(dto.getLongitud() != null ? dto.getLongitud() : null)
                .latitud(dto.getLatitud() != null ? dto.getLatitud() : null)
                .fechaSuceso(dto.getFecha_hecho() != null ? dto.getFecha_hecho() : null)
                .fechaCarga(dto.getCreated_at())
                .fechaModificacion(dto.getUpdated_at())
                .id_usuarioOrigen(dto.getId_usuarioOrigen())
                .origenApiNombre(dto.getOrigenApiNombre())
                .origen(dto.getOrigen())
                .eliminado(false)
                .build();
    }

    public static HechoOutputDTO toDTO(Hecho hecho, EnumAlgoritmoConsenso algoritmo) {
        return HechoOutputDTO.builder()
                .id(hecho.getId())
                .titulo(hecho.getTitulo())
                .categoria(hecho.getCategoria().getNombre())
                .descripcion(hecho.getDescripcion())
                .paths_multimedia(hecho.getMultimedias())

                .fuente(hecho.getFuente())
                .ubicacion(new UbicacionDTO(hecho.getLatitud(), hecho.getLongitud()))
                .id_usuario_origen(hecho.getId_usuarioOrigen())

                .estaConsensuado(hecho.estaConsensudadoPor(algoritmo))
                .fecha_carga(hecho.getFechaCarga() != null ? hecho.getFechaCarga() : null)
                .fecha_acontecimiento(hecho.getFechaSuceso() != null ? hecho.getFechaSuceso() : null)
                .fecha_modificacion(hecho.getFechaModificacion())

                .origen(hecho.getOrigen())
                .origen_api_nombre(hecho.getOrigenApiNombre())

                .build();
    }
}
