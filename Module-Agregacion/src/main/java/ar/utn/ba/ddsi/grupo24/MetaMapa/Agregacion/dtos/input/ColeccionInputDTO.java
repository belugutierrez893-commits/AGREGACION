package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso.EnumAlgoritmoConsenso;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class ColeccionInputDTO {
    private String titulo;
    private String descripcion;
    private EnumAlgoritmoConsenso algoritmoDeConsenso;
    private List<Fuente> fuentesAsociadas;
    private CriteriosDTO criteriosPertenencia;
}
