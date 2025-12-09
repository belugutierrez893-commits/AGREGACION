package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;

import java.util.List;

public interface IAlgoritmoConsenso {
    EnumAlgoritmoConsenso getEnumAlgoritmo();

    boolean estaConsensuado(Hecho hecho, List<Hecho> todosLosHechos);
}
