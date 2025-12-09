package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.CriteriosDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.CriteriosQueryParams;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.criterios.*;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.domain.Specification;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

@Slf4j
@UtilityClass
public class CriteriosMapper {
    public static List<Criterio> toList(CriteriosDTO dto) {
        List<Criterio> criterios = new ArrayList<>();
        if (dto.getTitulo() != null) criterios.add(new CriterioXTitulo(dto.getTitulo()));
        if (dto.getCategoria() != null) criterios.add(new CriterioXCategoria(dto.getCategoria()));
        if (dto.getDescripcion() != null) criterios.add(new CriterioXDescripcion(dto.getDescripcion()));
        if (dto.getFechaCargaDesde() != null) criterios.add(new CriterioXFechaCargaDesde(dto.getFechaCargaDesde()));
        if (dto.getFechaCargaHasta() != null) criterios.add(new CriterioXFechaCargaHasta(dto.getFechaCargaHasta()));
        if (dto.getFechaSucesoDesde() != null) criterios.add(new CriterioXFechaSucesoDesde(dto.getFechaSucesoDesde()));
        if (dto.getFechaSucesoHasta() != null) criterios.add(new CriterioXFechaSucesoHasta(dto.getFechaSucesoHasta()));
        if (dto.getDataset() != null) criterios.add(new CriterioXDataset(dto.getDataset()));
        if (dto.getUsuarioId() != null) criterios.add(new CriterioXUsuario(dto.getUsuarioId()));
        if (dto.getEsMultimedia() != null) criterios.add(new CriterioXMultimedia(dto.getEsMultimedia()));

//        log.info("CriteriosFiltro: {}", criterios);
        return criterios;
    }

    public static Specification<Hecho> toHechoSpec(CriteriosDTO dto) {
        List<Criterio> criteriosFiltro = CriteriosMapper.toList(dto);
        Specification<Hecho> spec = Specification.unrestricted();
        for (Criterio criterio : criteriosFiltro) {
            spec = spec.and(criterio.toSpec());
        }
        return spec;
    }
}
