package ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.calculators;

import ar.utn.ba.ddsi.grupo24.MetaMapa.Estadisticas.dtos.HechoDTO;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HoraMasFrecuentePorCategoriaCalculator {

    public Map<String, Integer> calcular(List<HechoDTO> hechos) {
        return hechos.stream()
                .collect(Collectors.groupingBy(HechoDTO::categoria, Collectors.collectingAndThen(
                        Collectors.groupingBy(this::horaDelHecho, Collectors.counting()),
                        horaMap -> horaMap.entrySet().stream()
                                .max(Map.Entry.comparingByValue())
                                .map(e -> Integer.parseInt(e.getKey()))
                                .orElse(-1)
                )));
    }

    private String horaDelHecho(HechoDTO h) {
        try {
            LocalDateTime dateTime = LocalDateTime.parse(h.fechaAcontecimiento(), DateTimeFormatter.ISO_DATE_TIME);
            return String.valueOf(dateTime.getHour());
        } catch (Exception e) {
            return "0"; // fallback
        }
    }
}
