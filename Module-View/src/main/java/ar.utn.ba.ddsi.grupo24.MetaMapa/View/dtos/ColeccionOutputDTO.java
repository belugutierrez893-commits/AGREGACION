package ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ColeccionOutputDTO {
    private String titulo;
    private String descripcion;
    private AlgoritmoDeConsenso algoritmoDeConsenso;
    private List<Fuente> fuentesAsociadas = new ArrayList<>();
    private CriteriosPertenenciaDTO criteriosPertenencia;
}
