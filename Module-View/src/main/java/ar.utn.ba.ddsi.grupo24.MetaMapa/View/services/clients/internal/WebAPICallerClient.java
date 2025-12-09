package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.internal;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.HechoDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.exceptions.NotFoundException;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

/**
 * Servicio genérico para hacer llamadas HTTP con reintento de petición
 */
@Component
public class WebAPICallerClient {

    private final WebClient webClient;

    public WebAPICallerClient(WebClient webClient) {
        this.webClient = webClient;
    }

    /**
     * Ejecuta una llamada a la API con reintento si la sesión continúa
     *
     * @param apiCall función que ejecuta la llamada a la API
     * @return resultado de la llamada a la API
     */
    public <T> T executeWithTokenRetry(ApiCall<T> apiCall) {

        try {
            // Primer intento con el token actual
            return apiCall.execute();
        } catch (WebClientResponseException e) {
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                try {


                    // Intentar de nuevo la misma llamada, internamente refresca el token
                    return apiCall.execute();
                } catch (Exception refreshError) {
                    throw new RuntimeException("Error al refrescar token y reintentar: " + refreshError.getMessage(), refreshError);
                }
            }
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new NotFoundException(e.getMessage());
            }
            throw new RuntimeException("Error en llamada al API: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new RuntimeException("Error de conexión con el servicio: " + e.getMessage(), e);
        }
    }

    /**
     * Ejecuta una llamada HTTP GET
     */
    public <T> T get(String url, Class<T> responseType) {
        return executeWithTokenRetry(() ->
                webClient
                        .get()
                        .uri(url)
                        .retrieve()
                        .bodyToMono(responseType)
                        .block()
        );
    }

    /**
     * Ejecuta una llamada HTTP GET que retorna una lista
     */
    public <T> java.util.List<T> getList(String url, Class<T> responseType) {
        return executeWithTokenRetry(() ->
                webClient
                        .get()
                        .uri(url)
                        .retrieve()
                        .bodyToFlux(responseType)
                        .collectList()
                        .block()
        );
    }

    /**
     * Ejecuta una llamada HTTP GET con un token específico (sin usar sesión)
     */
    public <T> T getWithAccessToken(String url, String accessToken, Class<T> responseType) {
        try {
            return webClient
                    .get()
                    .uri(url)
                    .header("Authorization", "Bearer " + accessToken)
                    .retrieve()
                    .bodyToMono(responseType)
                    .block();
        } catch (Exception e) {
            throw new RuntimeException("Error en llamada al API: " + e.getMessage(), e);
        }
    }

    /**
     * Ejecuta una llamada HTTP POST
     */
    public <T> T post(String url, Object body, Class<T> responseType) {
        return executeWithTokenRetry(() ->
                webClient
                        .post()
                        .uri(url)
                        .bodyValue(body)
                        .retrieve()
                        .bodyToMono(responseType)
                        .block()
        );
    }

    public <T> T postMultipartFormData(String url, MultiValueMap<String, HttpEntity<?>> body, Class<T> responseType) {
        return executeWithTokenRetry(() ->
                webClient
                        .post()
                        .uri(url)
                        .contentType(MediaType.MULTIPART_FORM_DATA)
                        .bodyValue(body)
                        .retrieve()
                        .bodyToMono(responseType)
                        .block()
        );
    }

    /**
     * Ejecuta una llamada HTTP PUT
     */
    public <T> T put(String url, Object body, Class<T> responseType) {
        return executeWithTokenRetry(() ->
                webClient
                        .put()
                        .uri(url)
                        .bodyValue(body)
                        .retrieve()
                        .bodyToMono(responseType)
                        .block()
        );
    }

    /**
     * Ejecuta una llamada HTTP DELETE
     */
    public void delete(String url) {
        executeWithTokenRetry(() -> {
            webClient
                    .delete()
                    .uri(url)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();
            return null;
        });
    }

    /**
     * Interfaz funcional para ejecutar llamadas a la API
     */
    @FunctionalInterface
    public interface ApiCall<T> {
        T execute() throws Exception;
    }
}
