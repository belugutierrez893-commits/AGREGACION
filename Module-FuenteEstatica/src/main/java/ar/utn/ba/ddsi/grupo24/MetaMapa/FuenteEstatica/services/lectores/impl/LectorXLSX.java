package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.lectores.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.lectores.ILector;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;


public class LectorXLSX implements ILector  {
    @Override
    public List<Hecho> extraerHechos(Path pathDeHecho) throws IOException {
        return List.of(); // TODO: implementar
    }
}
