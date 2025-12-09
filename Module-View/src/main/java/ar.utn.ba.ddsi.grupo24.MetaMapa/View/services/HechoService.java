package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.HechoDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.HechoInputDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.exceptions.NotFoundException;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.IAgregacionClient;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.clients.IDinamicaClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
//@Primary
@RequiredArgsConstructor
public class HechoService implements IHechoService {

    private final IAgregacionClient agregacionClient;

    private final IDinamicaClient dinamicaClient;

    @Override
    public Optional<HechoDTO> obtenerHechoById(Long id) {
        try {
            HechoDTO hechoDTO = agregacionClient.obtenerHechoById(id);
            return Optional.of(hechoDTO);
        }
        catch (NotFoundException e) {
            return Optional.empty();
        }
    }

    @Override
    public void enviarNuevoHecho(HechoInputDTO hechoDTO, List<MultipartFile> archivos) throws IOException {
        MultipartBodyBuilder builder = new MultipartBodyBuilder();

        builder.part("hecho", hechoDTO, MediaType.APPLICATION_JSON);

        if (archivos != null) {
            for (MultipartFile archivo : archivos) {
                if (!archivo.isEmpty()) {
                    builder.part("multimedia", archivo.getResource());
                }
            }
        }
        var multipartBody = builder.build();

        this.dinamicaClient.enviarNuevoHecho(multipartBody);
    }

    @Override
    public void actualizarHecho(HechoDTO hechoDTO, Long id) {
        // Llamada al client de agregación para actualizar
        this.dinamicaClient.actualizarHecho(hechoDTO, id);
    }

    @Override
    public List<HechoDTO> obtenerHechosByIdUsuario(String id) {
        return this.agregacionClient.obtenerHechoByIdUsuario(id);
    }

}
