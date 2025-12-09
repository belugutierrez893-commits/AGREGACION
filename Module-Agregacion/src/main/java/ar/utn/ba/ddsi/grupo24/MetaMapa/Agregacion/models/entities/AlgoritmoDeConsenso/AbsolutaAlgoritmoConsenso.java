package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;

import java.util.Arrays;
import java.util.List;

public class AbsolutaAlgoritmoConsenso implements IAlgoritmoConsenso {
    @Override
    public EnumAlgoritmoConsenso getEnumAlgoritmo() {
        return EnumAlgoritmoConsenso.ABSOLUTA;
    }

    @Override
    public boolean estaConsensuado(Hecho hecho, List<Hecho> todosLosHechos) {
        List<Fuente> todasLasFuentes = Arrays.stream(Fuente.values()).toList();

        List<Fuente> fuentesQueValidanElHecho = todosLosHechos.stream()
                .filter(h-> h.esIgualAOtro(hecho))
                .map(Hecho::getFuente)
                .toList();

        return fuentesQueValidanElHecho.containsAll(todasLasFuentes);
    }

}