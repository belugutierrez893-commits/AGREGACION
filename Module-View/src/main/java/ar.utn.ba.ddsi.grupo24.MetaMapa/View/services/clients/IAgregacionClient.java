package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.*;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.exceptions.NotFoundException;

import java.util.List;

public interface IAgregacionClient {
    HechoDTO obtenerHechoById(Long id) throws NotFoundException;

    HechosPaginadaDTO obtenerHechos(Integer page, Integer per_page, String sort);

    ColeccionDTO buscarColeccionByHandle(String handle) throws NotFoundException;

    ColeccionPaginadoDTO buscarColeccionPaginado(Integer page, Integer per_page, Integer hechos_limit, String sort);

    ColeccionDTO crearColeccion(ColeccionOutputDTO coleccionDto);

    ColeccionDTO actualizarColeccion(String handle, ColeccionOutputDTO coleccionDto);

    List<HechoDTO> obtenerHechosDeColeccion(String handle, Boolean navegacionCurada);

    void eliminarColeccion(String handle);

    List<String> obtenerCategorias();

    List<HechoDTO> obtenerHechoByIdUsuario(String id);
}
