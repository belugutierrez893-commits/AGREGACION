package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.services;


import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;

public interface INormalizadorService {
    void cargarDiccionario();
    void normalizar(Hecho hecho);
}

