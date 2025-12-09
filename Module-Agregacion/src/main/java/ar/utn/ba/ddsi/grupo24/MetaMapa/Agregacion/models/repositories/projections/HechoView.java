package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.repositories.projections;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;

public interface HechoView {
    Long getId();
    Long getIdExterno();
    Fuente getFuente();
    String getOrigenApiNombre();

    default Boolean esMismaIdentidad(Hecho hecho) {
        if (this.getFuente() == Fuente.PROXY) {
            return this.getFuente().equals(hecho.getFuente())
                    && this.getOrigenApiNombre().equals(hecho.getOrigenApiNombre())
                    && this.getIdExterno().equals(hecho.getIdExterno());
        }

        return this.getFuente().equals(hecho.getFuente())
                && this.getIdExterno().equals(hecho.getIdExterno());
    }
}
