package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;

import java.util.List;

public class MultiplesMencionesAlgoritmoConsenso implements IAlgoritmoConsenso {

    @Override
    public EnumAlgoritmoConsenso getEnumAlgoritmo() {
        return EnumAlgoritmoConsenso.MULTIPLES_MENCIONES;
    }

    @Override
    public boolean estaConsensuado(Hecho hecho, List<Hecho> todosLosHechos) {
        return false;
    }
}
