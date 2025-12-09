package ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos;

import lombok.Getter;

@Getter
public enum AlgoritmoDeConsenso {
    MULTIPLES_MENCIONES(0, "Múltiples menciones"),
    MAYORIA_SIMPLE(1, "Mayoría simple"),
    ABSOLUTA(2, "Absoluta");

    private final int id;
    private final String label;

    AlgoritmoDeConsenso(int id, String label) {
        this.id = id;
        this.label = label;
    }
}
