package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.output;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Hecho;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class ObtencionColeccionOutputDTO {
    private String handle;
    private String titulo;
    private String descripcion;
    private List<Fuente> fuentesOrigen;
    private List<Hecho> hechos;
//    private List<CriterioDePertenencia> filtros;

}

//tarea -> como se retornan los datos si algunas propiedades son objetos?