package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.calculators;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos.HechoDTO;

import java.util.*;
import java.util.stream.Collectors;

public class ProvinciaMasReportesPorCategoriaCalculator {

    public Map<String, String> calcular(List<HechoDTO> hechos) {
        // Agrupo por categoría
        Map<String, List<HechoDTO>> hechosPorCategoria = hechos.stream()
                .collect(Collectors.groupingBy(HechoDTO::categoria));

        // Por cada categoría, busco la provincia más frecuente
        return hechosPorCategoria.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().stream()
                                .collect(Collectors.groupingBy(
                                        h -> h.ubicacion().provincia(),
                                        Collectors.counting()
                                ))
                                .entrySet().stream()
                                .max(Map.Entry.comparingByValue())
                                .map(Map.Entry::getKey)
                                .orElse("Sin datos")
                ));
    }
}
