package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.calculators;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos.HechoDTO;
import java.util.*;
import java.util.stream.Collectors;

public class ProvinciaMasReportesPorColeccionCalculator {

    public Map<String, String> calcular(List<HechoDTO> hechos) {
        if (hechos == null || hechos.isEmpty()) return Collections.emptyMap();

        // Agrupamos por colección y provincia, y contamos
        Map<String, Map<String, Long>> conteo = hechos.stream()
                .filter(h -> h.ubicacion() != null && h.ubicacion().provincia() != null && h.coleccion() != null)
                .collect(Collectors.groupingBy(
                        HechoDTO::coleccion,
                        Collectors.groupingBy(h -> h.ubicacion().provincia(), Collectors.counting())
                ));

        // Para cada colección, elegimos la provincia con más reportes
        Map<String, String> resultadoPorColeccion = new HashMap<>();
        for (Map.Entry<String, Map<String, Long>> entry : conteo.entrySet()) {
            String coleccion = entry.getKey();
            Map<String, Long> provincias = entry.getValue();

            String provinciaMasReportes = provincias.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse("Sin datos");

            resultadoPorColeccion.put(coleccion, provinciaMasReportes);
        }

        return resultadoPorColeccion;
    }
}
