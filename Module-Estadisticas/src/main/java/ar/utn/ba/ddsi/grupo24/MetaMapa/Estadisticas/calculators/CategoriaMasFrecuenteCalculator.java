package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.calculators;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos.HechoDTO;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CategoriaMasFrecuenteCalculator {

    public String calcular(List<HechoDTO> hechos) {
        return hechos.stream()
                .collect(Collectors.groupingBy(HechoDTO::categoria, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Sin datos");
    }
}
