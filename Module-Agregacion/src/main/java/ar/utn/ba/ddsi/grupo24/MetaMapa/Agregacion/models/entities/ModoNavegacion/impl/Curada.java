package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.ModoNavegacion.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.HechosMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output.HechoOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso.IAlgoritmoConsenso;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Coleccion;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.ModoNavegacion.ModoNavegacion;

import java.util.List;

public class Curada implements ModoNavegacion {

    IAlgoritmoConsenso algoritmo;

    @Override
    public List<HechoOutputDTO> navegarHechos(Coleccion coleccion) {
        List<Hecho> hechosConsensuados = coleccion.getHechos().stream().filter(h -> this.algoritmo.estaConsensuado(h,coleccion.getHechos())).toList();
        return hechosConsensuados.stream().map(hecho -> HechosMapper.toDTO(hecho, coleccion.getAlgoritmoDeConsenso())).toList();
    }
}
