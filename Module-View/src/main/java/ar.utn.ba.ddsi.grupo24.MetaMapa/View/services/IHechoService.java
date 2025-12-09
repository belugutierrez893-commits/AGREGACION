package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.HechoDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.HechoInputDTO;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface IHechoService {
    Optional<HechoDTO> obtenerHechoById(Long id);

    void enviarNuevoHecho(HechoInputDTO hechoDTO, List<MultipartFile> archivos) throws IOException;

    void actualizarHecho(HechoDTO hechoDTO, Long id);

    List<HechoDTO> obtenerHechosByIdUsuario(String id);
}