package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.HechoDTO;
import org.springframework.http.HttpEntity;
import org.springframework.util.MultiValueMap;

public interface IDinamicaClient {
    void enviarNuevoHecho(MultiValueMap<String, HttpEntity<?>> body);

    void actualizarHecho(HechoDTO hechoDTO, Long id);
}