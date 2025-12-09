package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.dtos.input;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.models.entities.criterios.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CriteriosQueryParams {
    private CriterioXTitulo titulo;
    private CriterioXCategoria categoria;
    private CriterioXDescripcion descripcion;
    private CriterioXFechaCargaDesde fechaCargaDesde;
    private CriterioXFechaCargaHasta fechaCargaHasta;
    private CriterioXFechaSucesoDesde fechaSucesoDesde;
    private CriterioXFechaSucesoHasta fechaSucesoHasta;
    private CriterioXDataset dataset;
    private CriterioXUsuario usuario; // TODO: falta implementar
    private CriterioXMultimedia multimedia;
}