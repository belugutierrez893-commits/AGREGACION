package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.input.HechoMetaMapaInputDTO;

public interface CriterioDePertenencia {
    Boolean cumpleCriterio(ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteProxy.dtos.input.HechoMetaMapaInputDTO hecho);
}
