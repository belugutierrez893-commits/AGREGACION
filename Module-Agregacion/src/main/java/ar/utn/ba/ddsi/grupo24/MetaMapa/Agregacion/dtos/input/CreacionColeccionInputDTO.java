package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.Fuente;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class CreacionColeccionInputDTO {
    private String titulo;
    private String descripcion;
    private List<Long> filtros;
    private List<Fuente> fuentes;
}
//lo necesario para la creacion de la coleccion
