package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.ModoNavegacion.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.HechosMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.HechoOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Coleccion;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.ModoNavegacion.ModoNavegacion;

import java.util.List;

public class Irrestricta implements ModoNavegacion {

    @Override
    public List<HechoOutputDTO> navegarHechos(Coleccion coleccion) {
        return coleccion.getHechos().stream().map(hecho -> HechosMapper.toDTO(hecho, coleccion.getAlgoritmoDeConsenso())).toList();
    }

//    @Override
//    public HechoOutputDTO hechoToOutput(Hecho h) {
//        HechoOutputDTO dto = new HechoOutputDTO();
//        dto.setId(h.getId());
//        dto.setExternalId(h.getIdExterno());
//        dto.setTitulo(h.getTitulo());
//        dto.setDescripcion(h.getDescripcion());
//        dto.setCategoria(h.getCategoria());
//        dto.setPath_multimedias(h.getMultimedias());
//        dto.setFuente(h.getFuente());
//        dto.setLongitud(h.getLongitud());
//        dto.setLatitud(h.getLatitud());
//        dto.setFecha_carga(h.getFechaCreacion() != null ? h.getFechaCreacion().atStartOfDay() : null);
//        dto.setId_usuario(h.getId_UsuarioOrigen());
//        dto.setFecha_acontecimiento(h.getFechaHecho() != null ? h.getFechaHecho().atStartOfDay() : null);
//        dto.setEliminado(Boolean.TRUE.equals(h.getEliminado()));
//        return dto;
//    }
}
