/*

package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.FakeServices;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.*;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.IColeccionService;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.IHechoService;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

@Service
@Primary
@Profile("fake")

public class FakeColeccionService implements IColeccionService {

    private final IHechoService hechoService;

    public FakeColeccionService(IHechoService hechoService) {
        this.hechoService = hechoService;
    }

    @Override
    public Optional<ColeccionDTO> obtenerColeccionByHandle(String handle) {
        return obtenerTodasLasColecciones().stream()
                .filter(c -> c.handle().equals(handle))
                .findFirst();
    }

    @Override
    public ColeccionDTO crearColeccion(ColeccionOutputDTO coleccionDto) {
        return null;
    }

    @Override
    public ColeccionDTO actualizarColeccion(String handle, ColeccionOutputDTO coleccionDto) {
        return null;
    }

    public List<ColeccionDTO> obtenerTodasLasColecciones() {
        // Usamos algunos hechos de prueba reutilizando el fake de HechoService
        // Colección 1 - Historia
        List<HechoDTO> hechosHistoricos = List.of(
                hechoService.obtenerHechoById(1L).get(),
                hechoService.obtenerHechoById(2L).get(),
                hechoService.obtenerHechoById(3L).get()
        );

        // Colección 2 - Ciencia
        List<HechoDTO> hechosCientificos = List.of(
                hechoService.obtenerHechoById(4L).get(),
                hechoService.obtenerHechoById(5L).get(),
                hechoService.obtenerHechoById(6L).get()
        );

        // Colección 3 - Cultura y Sociedad
        List<HechoDTO> hechosCulturales = List.of(
                hechoService.obtenerHechoById(7L).get(),
                hechoService.obtenerHechoById(8L).get(),
                hechoService.obtenerHechoById(9L).get()
        );

        // Colección 4 - Tecnología
        List<HechoDTO> hechosTecnologicos = List.of(
                hechoService.obtenerHechoById(2L).get(), // reusamos alguno si querés mezclar un poco
                hechoService.obtenerHechoById(10L).get(),
                hechoService.obtenerHechoById(11L).get()
        );

        // Colección 5 - Medioambiente
        List<HechoDTO> hechosAmbientales = List.of(
                hechoService.obtenerHechoById(3L).get(),
                hechoService.obtenerHechoById(9L).get(),
                hechoService.obtenerHechoById(12L).get()
        );

        return List.of(
                new ColeccionDTO(
                        "1",
                        "Colección Histórica",
                        "Recopilación de eventos que marcaron el rumbo de la humanidad a lo largo del tiempo.",
                        hechosHistoricos,
                        "",
                        List.of(Fuente.DINAMICA, Fuente.PROXY),
                        null,
                        AlgoritmoDeConsenso.MAYORIA_SIMPLE
                ),
                new ColeccionDTO(
                        "2",
                        "Colección Científica",
                        "Descubrimientos y avances que cambiaron nuestra comprensión del universo.",
                        hechosCientificos,
                        "",
                        List.of(Fuente.ESTATICA),
                        null,
                        AlgoritmoDeConsenso.MAYORIA_SIMPLE
                ),
                new ColeccionDTO(
                        "3",
                        "Colección Cultural",
                        "Manifestaciones artísticas, tradiciones y movimientos sociales que definieron generaciones.",
                        hechosCulturales,
                        "",
                        List.of(Fuente.DINAMICA, Fuente.PROXY),
                        null,
                        AlgoritmoDeConsenso.MAYORIA_SIMPLE
                ),
                new ColeccionDTO(
                        "4",
                        "Colección Tecnológica",
                        "Innovaciones que transformaron la forma en que vivimos, trabajamos y nos comunicamos.",
                        hechosTecnologicos,
                        "",
                        List.of(Fuente.DINAMICA, Fuente.PROXY),
                        null,
                        AlgoritmoDeConsenso.MAYORIA_SIMPLE
                ),
                new ColeccionDTO(
                        "5",
                        "Colección Ambiental",
                        "Eventos y campañas dedicadas a la conservación y protección del planeta.",
                        hechosAmbientales,
                        "",
                        List.of(Fuente.DINAMICA, Fuente.PROXY),
                        null,
                        AlgoritmoDeConsenso.MAYORIA_SIMPLE
                ),
                new ColeccionDTO(
                        "6",
                        "Colección Arqueológica",
                        "Descubrimientos claves de civilizaciones antiguas alrededor del mundo.",
                        List.of(
                                hechoService.obtenerHechoById(13L).get(),
                                hechoService.obtenerHechoById(14L).get(),
                                hechoService.obtenerHechoById(15L).get()
                        ),
                        "",
                        List.of(Fuente.DINAMICA, Fuente.PROXY),
                        null,
                        AlgoritmoDeConsenso.MAYORIA_SIMPLE
                ),
                new ColeccionDTO(
                        "7",
                        "Colección Naturaleza Salvaje",
                        "Fenómenos naturales y especies emblemáticas que inspiran asombro.",
                        List.of(
                                hechoService.obtenerHechoById(16L).get(),
                                hechoService.obtenerHechoById(17L).get(),
                                hechoService.obtenerHechoById(18L).get(),
                                hechoService.obtenerHechoById(19L).get()
                        ),
                        "",
                        List.of(Fuente.DINAMICA, Fuente.PROXY),
                        null,
                        AlgoritmoDeConsenso.MAYORIA_SIMPLE
                ),
                new ColeccionDTO(
                        "8",
                        "Colección Vacía 1",
                        "Colección creada a modo de prueba sin hechos asociados.",
                        List.of(),
                        "",
                        List.of(Fuente.DINAMICA, Fuente.PROXY),
                        null,
                        AlgoritmoDeConsenso.MAYORIA_SIMPLE
                ),
                new ColeccionDTO(
                        "9",
                        "Colección Vacía 2",
                        "Otra colección vacía para validar comportamientos de UI y backend.",
                        List.of(),
                        "",
                        List.of(),
                        null,
                        AlgoritmoDeConsenso.MAYORIA_SIMPLE
                ),
                new ColeccionDTO(
                        "10",
                        "Colección Grandes Innovaciones",
                        "Innovaciones y descubrimientos que marcaron nuevos paradigmas en distintas áreas.",
                        List.of(
                                hechoService.obtenerHechoById(20L).get(),
                                hechoService.obtenerHechoById(21L).get(),
                                hechoService.obtenerHechoById(22L).get()
                        ),
                        "",
                        List.of(Fuente.DINAMICA, Fuente.PROXY),
                        null,
                        AlgoritmoDeConsenso.MAYORIA_SIMPLE
                ),
                new ColeccionDTO(
                        "11",
                        "Colección Exploraciones Modernas",
                        "Exploraciones terrestres, marinas y espaciales destacadas del último siglo.",
                        List.of(
                                hechoService.obtenerHechoById(21L).get(),
                                hechoService.obtenerHechoById(20L).get()
                        ),
                        "",
                        List.of(Fuente.DINAMICA, Fuente.PROXY),
                        null,
                        AlgoritmoDeConsenso.MAYORIA_SIMPLE
                ),
                new ColeccionDTO(
                        "12",
                        "Colección Megacolección Prueba",
                        "Colección extensa para probar scroll, performance y paginación.",
                        List.of(
                                hechoService.obtenerHechoById(20L).get(),
                                hechoService.obtenerHechoById(21L).get(),
                                hechoService.obtenerHechoById(15L).get(),
                                hechoService.obtenerHechoById(3L).get(),
                                hechoService.obtenerHechoById(7L).get(),
                                hechoService.obtenerHechoById(22L).get(),
                                hechoService.obtenerHechoById(19L).get(),
                                hechoService.obtenerHechoById(12L).get(),
                                hechoService.obtenerHechoById(10L).get(),
                                hechoService.obtenerHechoById(9L).get()
                        ),
                        "",
                        List.of(Fuente.DINAMICA, Fuente.PROXY),
                        null,
                        AlgoritmoDeConsenso.MAYORIA_SIMPLE
                )
        );
    }

    //Copy Pasteado de Oscar.

    @Override
    public List<Integer> listaNumerosDePaginas(ColeccionPaginadoDTO pagina, Integer cantidadPaginasRadio) {
        int cantPagPosteriores = pagina.total_pages() - 1 - pagina.current_page();
        int pagActual = pagina.current_page();

        return IntStream.rangeClosed(1 + pagActual - Integer.min(pagActual, cantidadPaginasRadio),
                        1 + pagActual + Integer.min(cantPagPosteriores, cantidadPaginasRadio))
                .boxed()
                .toList();
    }


    // Para asegurarme de que las colecciones tengan como mucho la cantidad hechosLimit de hechos cada una.
    public ColeccionPaginadoDTO buscarColeccionesPaginado(Integer page, Integer per_page, Integer hechos_limit) {
        ColeccionPaginadoDTO dto = new ColeccionPaginadoDTO(
                0,
                obtenerTodasLasColecciones(),
                false,
                true,
                10,
                10,
                10L
        );

        List<ColeccionDTO> coleccionesConMenosHechos = dto.data()
                .stream()
                .map(coleccionDTO -> {
                    List<HechoDTO> hechos = coleccionDTO.hechos();
                    int limit = Math.min(hechos.size(), hechos_limit);
                    return coleccionDTO.withHechos(hechos.subList(0, limit));
                })
                .toList();

        return dto.withData(coleccionesConMenosHechos);
    }


    @Override
    public List<HechoDTO> obtenerHechosDeColeccion(String handle, Boolean navegacionCurada) {

        // Buscamos la colección
        Optional<ColeccionDTO> coleccionOpt = obtenerColeccionByHandle(handle);

        if (coleccionOpt.isEmpty()) {
            return List.of(); // No existe -> lista vacía
        }

        ColeccionDTO coleccion = coleccionOpt.get();
        List<HechoDTO> hechos = coleccion.hechos();

        // Si la navegación NO es curada, retornamos todos los hechos
        if (navegacionCurada == null || !navegacionCurada) {
            return hechos;
        }

        // Navegación curada: Ejemplo simple -> solo mostrar hechos provenientes de fuentes ESTÁTICAS
        // (esto se puede ajustar dependiendo tu modelo real)
        boolean tieneFuenteEstatica = coleccion.fuentesAsociadas().contains(Fuente.ESTATICA);

        if (tieneFuenteEstatica) {
            // Si tuvieras dentro de HechoDTO una fuente real, acá filtrarías
            // Como son fake, devolvemos todos (curado leve)
            return hechos;
        }

        // Si no tiene fuente estática -> colección no curada -> vacía
        return List.of();
    }


    @Override
    public void eliminarColeccion(String handle) {
        // Solo mostramos por consola para simular la acción
        System.out.println("FAKE: Eliminando colección con handle = " + handle);
    }

    @Override
    public List<String> obtenerCategorias(){
        return null;
    }
}

*/
