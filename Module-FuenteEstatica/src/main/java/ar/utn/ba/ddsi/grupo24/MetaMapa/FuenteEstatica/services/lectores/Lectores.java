package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.lectores;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.lectores.impl.LectorCSV;
import lombok.experimental.UtilityClass;

import java.nio.file.Path;
import java.util.Map;
import java.util.Set;

@UtilityClass // métodos static por default
public class Lectores { // ¡Ojo! Esto no es un Factory

    private static final Map<String, ILector> lectorMap = Map.of( // TODO: OJOTA!!! Chequear que no existan bugs extraños.
//            ".xlsx", new LectorXLSX(),
            ".csv", new LectorCSV()
    );

    public static ILector getParaExtension(Path path) {
        String fileName = path.getFileName().toString().toLowerCase();

        for (String extension : lectorMap.keySet()) { // TODO: Creo que se puede optimizar.
            if (fileName.endsWith(extension)) {
                return lectorMap.get(extension);
            }
        }
        // si ninguno de los anteriores cumple, entonces retornar null --> debe ser interpretado como que es archivo no soportado.
        return null;
    }

    public static Set<String> extensionesSoportadas() {
        return lectorMap.keySet();
    }

}
