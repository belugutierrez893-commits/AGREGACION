package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input.CriteriosDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.AlgoritmoDeConsenso.EnumAlgoritmoConsenso;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Builder
public class ColeccionOutputDTO {
    private String handle;
    private String titulo;
    private String descripcion;
    private List<HechoOutputDTO> hechos; // ---> alberga una muestra de los hechos de la coleccion
    private String url_endpoint_hechos_de_colecccion; // ---> esto es para que el Front acceda a todos los hechos
    private List<Fuente> fuentesAsociadas;
    private EnumAlgoritmoConsenso algoritmoDeConsenso;
    private CriteriosDTO criteriosPertenencia;
//    private List<String> criteriosDePertenencia; // ---> al front le interesa conocer los criterios de pertenencia de cada coleccion ?
    //private List<String> fuentesAConsumir;
}
