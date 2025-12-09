package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.ColeccionDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.ColeccionOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.ColeccionPaginadoDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.HechoDTO;

import java.util.List;
import java.util.Optional;

public interface IColeccionService {

    ColeccionPaginadoDTO buscarColeccionesPaginado(Integer page, Integer per_page, Integer hechos_limit);

    List<Integer> listaNumerosDePaginas(ColeccionPaginadoDTO pagina, Integer cantidadPaginasRadio);

    Optional<ColeccionDTO> obtenerColeccionByHandle(String handle);

    ColeccionDTO crearColeccion(ColeccionOutputDTO coleccionDto);

    ColeccionDTO actualizarColeccion(String handle, ColeccionOutputDTO coleccionDto);

    List<HechoDTO> obtenerHechosDeColeccion(String handle, Boolean navegacionCurada);

    void eliminarColeccion(String handle);

    List<String> obtenerCategorias();
}
