package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos.*;

public interface IEstadisticasService {
    public void actualizarEstadisticas();
    public EstadisticaOutputDTO calcularEstadisticas(EstadisticaInputDTO input);
}
