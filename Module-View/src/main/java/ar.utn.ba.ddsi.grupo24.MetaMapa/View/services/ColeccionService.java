package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.ColeccionDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.ColeccionOutputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.ColeccionPaginadoDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.HechoDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.IAgregacionClient;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.internal.WebAPICallerClient;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

@Service
@Primary
@RequiredArgsConstructor
public class ColeccionService implements IColeccionService {
    private final IAgregacionClient agregacionClient;
    private final IHechoService hechoService;
    private final WebAPICallerClient webAPICallerClient;


    // Para asegurarme de que las colecciones tengan como mucho la cantidad hechosLimit de hechos cada una.
    public ColeccionPaginadoDTO buscarColeccionesPaginado(Integer page, Integer per_page, Integer hechos_limit) {
        ColeccionPaginadoDTO dto = agregacionClient.buscarColeccionPaginado(page, per_page, hechos_limit,"id");

        List<ColeccionDTO> coleccionesConMenosHechos = dto.data()
                .stream()
                .map(coleccionDTO ->
                        coleccionDTO.withHechos(coleccionDTO.hechos().subList(0, Math.min(hechos_limit, coleccionDTO.hechos().size()))))
                .toList();

        return dto.withData(coleccionesConMenosHechos);
    }

    public Optional<ColeccionDTO> obtenerColeccionByHandle(String handle) {
        ColeccionDTO dto = agregacionClient.buscarColeccionByHandle(handle);
        return Optional.ofNullable(dto);
    }

    @Override
    public ColeccionDTO crearColeccion(ColeccionOutputDTO coleccionDto) {
        return agregacionClient.crearColeccion(coleccionDto);
    }

    @Override
    public ColeccionDTO actualizarColeccion(String handle, ColeccionOutputDTO coleccionDto) {
        // Verificar que exista la colección
        agregacionClient.buscarColeccionByHandle(handle);

        return agregacionClient.actualizarColeccion(handle, coleccionDto);
    }

    @Override
    public List<HechoDTO> obtenerHechosDeColeccion(String handle, Boolean navegacionCurada) {
        return agregacionClient.obtenerHechosDeColeccion(handle, navegacionCurada);
    }

    @Override
    public void eliminarColeccion(String handle) {
        // Verificar que exista la colección
        agregacionClient.buscarColeccionByHandle(handle);

        agregacionClient.eliminarColeccion(handle);
    }

    @Override
    public List<String> obtenerCategorias() {
        return agregacionClient.obtenerCategorias();
    }

    //             <<--  <-- 3 4 ... 6 7 -->  -->>
    public List<Integer> listaNumerosDePaginas(ColeccionPaginadoDTO pagina, Integer cantidadPaginasRadio) {
        int cantPagPosteriores = pagina.total_pages() - 1 - pagina.current_page();
        int pagActual = pagina.current_page();

        return IntStream.rangeClosed(1 + pagActual - Integer.min(pagActual, cantidadPaginasRadio),
                        1 + pagActual + Integer.min(cantPagPosteriores, cantidadPaginasRadio))
                .boxed()
                .toList();
    }

}
