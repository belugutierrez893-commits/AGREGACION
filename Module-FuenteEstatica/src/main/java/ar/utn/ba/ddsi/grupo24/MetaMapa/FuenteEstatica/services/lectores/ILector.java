package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.lectores;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.Hecho;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public interface ILector {
    public List<Hecho> extraerHechos(Path pathDeHecho) throws IOException;
}
