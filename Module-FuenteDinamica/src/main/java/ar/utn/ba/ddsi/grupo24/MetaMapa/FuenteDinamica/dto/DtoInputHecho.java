package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.dto;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Data
public class DtoInputHecho {
    private String titulo;
    private String descripcion;
    private String categoria;
    private Double longitud;
    private Double latitud;
    private String fechaHecho; // se tiene q parsear
    private String id_UsuarioOrigen;
}
