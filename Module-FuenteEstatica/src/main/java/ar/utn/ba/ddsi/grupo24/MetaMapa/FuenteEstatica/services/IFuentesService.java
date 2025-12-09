package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.Hecho;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.List;
import java.util.Set;

public interface IFuentesService {
    public List<Archivo> encontrarArchivosSoportados() throws IOException;
    public Flux<Hecho> extraerHechosDeLasFuentes() throws IOException;
    public Set<String> getArchivosSoportados();

    public Mono<Void> subirArchivo(MultipartFile file);
}
