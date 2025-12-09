package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.ModoNavegacion;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.HechoOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Coleccion;

import java.util.List;

public interface ModoNavegacion {
    List<HechoOutputDTO> navegarHechos(Coleccion coleccion);
}
