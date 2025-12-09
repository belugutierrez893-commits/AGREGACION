package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.dtos;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.*;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.utils.LocalDateTimeParser;
import lombok.experimental.UtilityClass;
import org.springframework.data.domain.Page;

import java.util.List;

@UtilityClass // hace que los métodos sean static por default
public class HechoMapper {

    public static HechoDTO toHechoDTO(Hecho hecho) {

        // Validar que el hecho no sea nulo
        if (hecho == null) {
            return null;
        }

        return HechoDTO.builder()
                .id(hecho.getId())
                .titulo(hecho.getTitulo())
                .descripcion(hecho.getDescripcion())
                .categoria(hecho.getCategoria().getNombre())
                .latitud(hecho.getLatitud())
                .longitud(hecho.getLongitud())
                .created_at(hecho.getFechaCreacion())
                .fecha_hecho(hecho.getFechaHecho())
                .updated_at(hecho.getFechaModificacion())
//                .origen(hecho.getOrigen().toString()) // no hace falta si usamos el enum "fuente"
                .fuente(hecho.getFuente())
                .build();//faltaria agregar el boleano pero creo que no hace falta.
    }

    public static Hecho toHecho(List<String> camposDeHecho,String nombreCSV) {

        // Validar que la lista tenga al menos 6 elementos
        if (camposDeHecho == null || camposDeHecho.size() < 6) {
            return null;
        }

        return Hecho.builder()
                // ORDEN DE LOS CAMPOS:
                // Título (0)
                // Descripción (1)
                // Categoría (2)
                // Latitud (3)
                // Longitud (4)
                // Fecha del hecho (5)
                .titulo(camposDeHecho.get(0))
                .descripcion(camposDeHecho.get(1))
                .categoria(new Categoria(camposDeHecho.get(2)))
                .latitud(Double.parseDouble(camposDeHecho.get(3)))
                .longitud(Double.parseDouble(camposDeHecho.get(4)))
                .fechaHecho(LocalDateTimeParser.parseToArgentina(camposDeHecho.get(5)))
                .build();
        //falta agregar el caso de la lista de multimedia

    }

    public static PaginadaDTO<HechoDTO> toHechosPaginadaDTO(Page<Hecho> page) {

        List<HechoDTO> data = page.getContent().stream().map(HechoMapper::toHechoDTO).toList();

        return PaginadaDTO.<HechoDTO>builder()
                .current_page(page.getNumber())
                .data(data)
                .hasPrev(page.hasPrevious())
                .hasNext(page.hasNext())
                .total_pages(page.getTotalPages())
                .page_size(page.getSize())
                .total_items(page.getTotalElements())
                .build();
    }

}
