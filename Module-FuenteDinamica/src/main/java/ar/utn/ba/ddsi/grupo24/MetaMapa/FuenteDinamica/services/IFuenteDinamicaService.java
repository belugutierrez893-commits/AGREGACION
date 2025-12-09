package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.services;


import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.dto.DtoInputHecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.dto.DtoOutPutHecho;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface IFuenteDinamicaService {
    void crearHecho(DtoInputHecho dtoHecho, List<String> rutas) throws IOException;

    DtoOutPutHecho editarHecho(DtoInputHecho dto, Long id);

    List<DtoOutPutHecho> findAll();

    Boolean eliminarHechoPorId(Long id);

    List<String> guardarArchivos(List<MultipartFile> multimedia) throws IOException;
}
