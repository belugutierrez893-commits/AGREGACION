package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.lectores.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.lectores.ILector;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.RFC4180Parser;
import com.opencsv.exceptions.CsvValidationException;

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.dtos.HechoMapper;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.Hecho;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


// TODO: Sospecho FUERTEMENTE que puede ir un patrón Template Method. Es decir, debería cambiar implementación de interfaz por una herencia de clase.
public class LectorCSV implements ILector {

    private static final Logger logger = LoggerFactory.getLogger(LectorCSV.class);

    @Override
    public List<Hecho> extraerHechos(Path pathArchivoCSV) throws IOException {
        List<Hecho> hechosExtraidos = new ArrayList<>();

        try (CSVReader reader = new CSVReaderBuilder(new FileReader(pathArchivoCSV.toFile()))
                .withCSVParser(new RFC4180Parser())
                .build()) {

            String[] firstLine = reader.readNext();
            if (firstLine == null) {
                return hechosExtraidos; // Empty file
            }

            // ↓↓↓ No procesamos la primera línea porque es el header ↓↓↓
            // TODO: Tira error si la primera linea es un header row. El try catch lo soluciona. Hay que buscar solución más robusta
            try {
                processLine(firstLine, hechosExtraidos, pathArchivoCSV); // esta línea de código es necesario para que funcione correctamente
            }
            catch (Exception e) {
                logger.info("File has headers: {}", Arrays.toString(firstLine));
            }

            // Process remaining lines
            String[] nextLine;
            while ((nextLine = reader.readNext()) != null) {
                processLine(nextLine, hechosExtraidos, pathArchivoCSV);
            }

            logger.info("\u001B[32mSe ha procesado con éxito archivo CSV: {} \u001B[0m", pathArchivoCSV.getFileName());

        } catch (CsvValidationException e) {
            logger.error("Error validating CSV: ", e);
        } catch (IOException e) {
            logger.error("Error while processing CSV: ", e);
        }

        return hechosExtraidos;
    }


    private void processLine(String[] line, List<Hecho> hechosExtraidos, Path pathArchivoCSV) {
        List<String> campos = Arrays.asList(line);
        Hecho hechoNuevo = HechoMapper.toHecho(campos, pathArchivoCSV.getFileName().toString());
        if (hechoNuevo != null) {
            eliminarHechoRepetidoDeLista(hechoNuevo, hechosExtraidos);
            hechosExtraidos.add(hechoNuevo);
        }
    }

    private void eliminarHechoRepetidoDeLista(Hecho nuevoHecho, List<Hecho> listaDeHechos) {
        listaDeHechos.removeIf(hecho -> hecho.getTitulo().equals(nuevoHecho.getTitulo()));
    }
}