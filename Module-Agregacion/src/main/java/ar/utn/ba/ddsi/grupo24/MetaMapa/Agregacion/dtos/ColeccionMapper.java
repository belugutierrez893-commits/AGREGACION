package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.ColeccionInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.CriteriosDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.ColeccionOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Coleccion;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.criterios.*;
import lombok.experimental.UtilityClass;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@UtilityClass
public class ColeccionMapper {
    public static ColeccionOutputDTO toDTO(Coleccion coleccion) {
        return ColeccionOutputDTO
                .builder()
                .fuentesAsociadas(coleccion.getFuentes())
                .handle(coleccion.getHandle())
                .titulo(coleccion.getTitulo())
                .descripcion(coleccion.getDescripcion())
                .url_endpoint_hechos_de_colecccion("/colecciones/" + coleccion.getHandle() + "/hechos")
                .algoritmoDeConsenso(coleccion.getAlgoritmoDeConsenso())
                .criteriosPertenencia(toCriteriosDTO(coleccion.getCriteriosDePertenencia()))
                .build();
    }

    public static CriteriosDTO toCriteriosDTO(List<Criterio> criterios) {

        // Se podría poner un método a cada criterio, pero estaría rompiendo el modelo de capas
        CriteriosDTO criteriosDTO = new CriteriosDTO();

        for (Criterio criterio : criterios) {
            if(criterio instanceof CriterioXTitulo) {
                criteriosDTO.setTitulo(((CriterioXTitulo) criterio).getTitulo());
            }
            if(criterio instanceof CriterioXDescripcion) {
                criteriosDTO.setDescripcion(((CriterioXDescripcion) criterio).getDescripcion());
            }
            if(criterio instanceof CriterioXCategoria) {
                criteriosDTO.setCategoria(((CriterioXCategoria) criterio).getCategoria());
            }
            if(criterio instanceof CriterioXFechaSucesoDesde) {
                criteriosDTO.setFechaSucesoDesde(((CriterioXFechaSucesoDesde) criterio).getFechaDesde());
            }
            if(criterio instanceof CriterioXFechaSucesoHasta) {
                criteriosDTO.setFechaSucesoHasta(((CriterioXFechaSucesoHasta) criterio).getFechaHasta());
            }
            if(criterio instanceof CriterioXFechaCargaDesde) {
                criteriosDTO.setFechaCargaDesde(((CriterioXFechaCargaDesde) criterio).getFechaDesde());
            }
            if(criterio instanceof CriterioXFechaCargaHasta) {
                criteriosDTO.setFechaCargaHasta(((CriterioXFechaCargaHasta) criterio).getFechaHasta());
            }
        }
        return criteriosDTO;
    }

    public Coleccion toEntity(ColeccionInputDTO dto) {

        List<Criterio> criterios = toCriteriosEntityList(dto.getCriteriosPertenencia());

        return Coleccion.builder()
                .titulo(dto.getTitulo())
                .descripcion(dto.getDescripcion())
                .criteriosDePertenencia(criterios)
                .fuentes(dto.getFuentesAsociadas())
                .algoritmoDeConsenso(dto.getAlgoritmoDeConsenso())
                .build();
    }

    public static List<Criterio> toCriteriosEntityList(CriteriosDTO dto) {
        List<Criterio> criterios = new ArrayList<>();

        if (dto == null) {
            return criterios;
        }

        if (StringUtils.hasText(dto.getTitulo())) {
            CriterioXTitulo c = new CriterioXTitulo();
            c.setTitulo(dto.getTitulo());
            criterios.add(c);
        }

        if (StringUtils.hasText(dto.getCategoria())) {
            CriterioXCategoria c = new CriterioXCategoria();
            c.setCategoria(dto.getCategoria());
            criterios.add(c);
        }

        if (StringUtils.hasText(dto.getDescripcion())) {
            CriterioXDescripcion c = new CriterioXDescripcion();
            c.setDescripcion(dto.getDescripcion());
            criterios.add(c);
        }

        if (dto.getFechaCargaDesde() != null) {
            CriterioXFechaCargaDesde c = new CriterioXFechaCargaDesde();
            c.setFechaDesde(dto.getFechaCargaDesde());
            criterios.add(c);
        }

        if (dto.getFechaCargaHasta() != null) {
            CriterioXFechaCargaHasta c = new CriterioXFechaCargaHasta();
            c.setFechaHasta(dto.getFechaCargaHasta());
            criterios.add(c);
        }

        if (dto.getFechaSucesoDesde() != null) {
            CriterioXFechaSucesoDesde c = new CriterioXFechaSucesoDesde();
            c.setFechaDesde(dto.getFechaSucesoDesde());
            criterios.add(c);
        }

        if (dto.getFechaSucesoHasta() != null) {
            CriterioXFechaSucesoHasta c = new CriterioXFechaSucesoHasta();
            c.setFechaHasta(dto.getFechaSucesoHasta());
            criterios.add(c);
        }

        if (StringUtils.hasText(dto.getDataset())) {
            CriterioXDataset c = new CriterioXDataset();
            c.setNombreDataset(dto.getDataset());
            criterios.add(c);
        }

        if (dto.getUsuarioId() != null) {
            CriterioXUsuario c = new CriterioXUsuario();
            c.setUsuarioId(dto.getUsuarioId());
            criterios.add(c);
        }

        return criterios;
    }
}
