package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.*;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.exceptions.NotFoundException;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.IAgregacionClient;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.internal.WebAPICallerClient;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;


@Component
@Primary
@RequiredArgsConstructor
public class AgregacionClient implements IAgregacionClient {
    private final WebAPICallerClient webAPICallerClient;
    private final WebClient webClient = WebClient.builder().build();
    @Value("${agregacion.url}")
    private String agregacionUrl;

    @Override
    public HechoDTO obtenerHechoById(Long id) throws NotFoundException {
        return this.webAPICallerClient.get(agregacionUrl + "/hechos/" + id, HechoDTO.class);
    }

    @Override
    public HechosPaginadaDTO obtenerHechos(Integer page, Integer per_page, String sort) {
//        return this.webAPICallerClient.get(
//                agregacionUrl+"/hechos/?"+
//                        "page="+ page.toString()+ "&"+
//                        "per_page="+ per_page.toString()+ "&"+
//                        "sort="+ sort
//                , HechosPaginadaDTO.class);
        try {
            return this.webClient
                    .get()
                    .uri(agregacionUrl + "/hechos/?" +
                            "page=" + page.toString() + "&" +
                            "per_page=" + per_page.toString() + "&" +
                            "sort=" + sort
                    )
                    .retrieve()
                    .bodyToMono(HechosPaginadaDTO.class)
                    .block();
        } catch (WebClientRequestException e) {
            throw new RuntimeException("Error al intentar enviar una request.", e);
        }
    }

    @Override
    public ColeccionDTO buscarColeccionByHandle(String handle) throws NotFoundException {
        try {
            ColeccionDTO response = this.webClient
                    .get()
                    .uri(agregacionUrl + "/colecciones/" + handle)
                    .retrieve()
                    .bodyToMono(ColeccionDTO.class)
                    .block();
            // por si acaso
            if (response == null) {
                throw new NotFoundException("Colección", handle);
            }
            return response;

        } catch (WebClientResponseException.NotFound e) {
            throw new NotFoundException("Colección", handle);
        }
        catch (WebClientRequestException e) {
            throw new RuntimeException("Error al intentar enviar una request.", e);
        }
    }

    public ColeccionPaginadoDTO buscarColeccionPaginado(Integer page, Integer per_page, Integer hechos_limit, String sort) {
        try {
            return this.webClient
                    .get()
                    .uri(agregacionUrl + "/colecciones?" +
                            "page=" + page + "&size=" + per_page +
                            "&limiteHechosMuestraPorColeccion=" + hechos_limit)
                    .retrieve()
                    .bodyToMono(ColeccionPaginadoDTO.class)
                    .block();

        } catch (WebClientRequestException e) {
            throw new RuntimeException("Error al intentar enviar una request.", e);
        }
    }

    @Override
    public ColeccionDTO crearColeccion(ColeccionOutputDTO coleccionDto) {
        return webAPICallerClient.post(agregacionUrl + "/colecciones", coleccionDto, ColeccionDTO.class);
    }

    @Override
    public ColeccionDTO actualizarColeccion(String handle, ColeccionOutputDTO coleccionDto) {
        ColeccionDTO response = webAPICallerClient.put(agregacionUrl + "/colecciones/" + handle, coleccionDto, ColeccionDTO.class);
        if (response == null) {
            throw new RuntimeException("Error al actualizar la colección en el servicio externo");
        }
        return response;
    }

    @Override
    public List<HechoDTO> obtenerHechosDeColeccion(String handle, Boolean navegacionCurada) {
        return webAPICallerClient.getList(agregacionUrl + "/colecciones/" + handle +  "/hechos?navegacion_curada="
                        + navegacionCurada.toString() +"&paginado=false",
                HechoDTO.class);
    }

    @Override
    public void eliminarColeccion(String handle) {
        webAPICallerClient.delete(agregacionUrl + "/colecciones/" + handle);
    }

    @Override
    public List<String> obtenerCategorias() {
        String[] categoriasArray = webAPICallerClient.get(agregacionUrl + "/categorias", String[].class);

        if (categoriasArray == null) {
            return java.util.Collections.emptyList();
        }
        return java.util.Arrays.asList(categoriasArray);
    }

    @Override
    public List<HechoDTO> obtenerHechoByIdUsuario(String id) {
        return webAPICallerClient.getList(agregacionUrl + "/hechos?usuarioId="+id, HechoDTO.class);
    }

}
