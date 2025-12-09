package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.repositories.projections;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.Hecho;

public interface HechoView {
    Long getId();
    String getTitulo();

    default Boolean esLoMismo(Hecho hecho) {
        return hecho.getTitulo() != null
                && this.getTitulo().equals(hecho.getTitulo());
    }
}
