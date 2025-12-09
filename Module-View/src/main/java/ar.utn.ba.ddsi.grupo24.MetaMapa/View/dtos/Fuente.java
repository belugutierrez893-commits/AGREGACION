package ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos;

import lombok.Getter;

@Getter
public enum Fuente {
    ESTATICA(1, "Fuente estática", false),
    DINAMICA(2, "Fuente dinámica", false),
    PROXY(3, "Fuente proxy", false);

    private final int id;
    private final String label;
    private final boolean isRequired;

    Fuente(int id, String label, boolean required) {
        this.id = id;
        this.label = label;
        this.isRequired = required;
    }
}
