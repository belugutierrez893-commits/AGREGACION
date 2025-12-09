package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;

import java.util.Arrays;
import java.util.List;

public class MayoriaSimpleAlgoritmoConsenso implements IAlgoritmoConsenso {
    @Override
    public EnumAlgoritmoConsenso getEnumAlgoritmo() {
        return EnumAlgoritmoConsenso.MAYORIA_SIMPLE;
    }

    @Override
    public boolean estaConsensuado(Hecho hecho, List<Hecho> todosLosHechos) {
        Integer cantFuentes = Arrays.stream(Fuente.values()).toList().size();
        Integer cantParaQueSeaConsensuado = cantFuentes/2;

        //filtro ese hecho y cuento la cantidad de veces que aparece
        Integer ocurrencias = todosLosHechos.stream().filter(h -> h.esIgualAOtro(hecho)).toList().size();

        return ocurrencias>=cantParaQueSeaConsensuado;
    }

}
