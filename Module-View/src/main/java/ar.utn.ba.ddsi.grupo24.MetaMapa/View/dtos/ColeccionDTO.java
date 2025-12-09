package ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos;

import java.util.List;

public record ColeccionDTO(
        String handle,
        String titulo,
        String descripcion,
        List<HechoDTO> hechos,
        String url_endpoint_hechos_de_colecccion,
        List<Fuente> fuentesAsociadas,
        CriteriosPertenenciaDTO criteriosPertenencia,
        AlgoritmoDeConsenso algoritmoDeConsenso
) {
    public ColeccionDTO withHechos(List<HechoDTO> hechos) {
        return new ColeccionDTO(handle, titulo, descripcion, hechos, url_endpoint_hechos_de_colecccion,
                fuentesAsociadas, criteriosPertenencia, algoritmoDeConsenso);
    }
}