package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.lectores.ILector;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.lectores.Lectores;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;


public class Archivo {

    private static final Logger logger = LoggerFactory.getLogger(Archivo.class);
    private final Path path;
    private final ILector lector; // default null; significa que es archivo no utilizable

    public Archivo(Path path) {
        this.path = path;
        this.lector = Lectores.getParaExtension(path);
        if (estaSoportado()) {
            logger.info("\u001B[32mArchivo soportado: {}\u001B[0m", path.getFileName());
        } else {
            logger.error("Archivo no soportado: {}", path.getFileName());
        }
    }

    public List<Hecho> obtenerHechos() throws IOException {
        return lector.extraerHechos(path);
    }

    public boolean estaSoportado() {
        return lector != null;
    }

}
