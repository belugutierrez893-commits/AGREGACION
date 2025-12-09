package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.services.imple;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.dto.DtoInputHecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.dto.DtoOutPutHecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.services.IFuenteDinamicaService;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.models.repositories.IHechoRepositoryJPA;


import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.utils.LocalDateTimeParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FuenteDinamicaService implements IFuenteDinamicaService {

    private static final Logger logger = LoggerFactory.getLogger(FuenteDinamicaService.class);

    @Autowired
    private IHechoRepositoryJPA hechoRepository;

    @Value("${app.storage.path}")
    private String multimedia_carpeta_destino;
    @Value("${app.multimedia.endpoint}")
    private String multimedia_basepath;
    @Value("${app.public-url}")
    private String public_url_base;
    @Value("${server.port}")
    private String server_port;
    @Value("${app.hostname}")
    private String hostname;

    @Override
    public void crearHecho(DtoInputHecho dtoHecho, List<String> rutas) throws IOException {
        //verificar si la lista esta vacia
        Hecho hecho = this.instanciarHecho(dtoHecho,rutas);
        this.hechoRepository.save(hecho);
    }

    @Override
    public DtoOutPutHecho editarHecho(DtoInputHecho dto, Long id) {

        Hecho hechoAmodificar = this.obtenerHechoPorId(id);

        LocalDateTime fechaLimite = hechoAmodificar.getFechaCreacion().plusDays(7);

        if (fechaLimite.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("No se puede modificar el hecho con id="+id+". Se superó el plazo de 7 días desde su creación.");
        }

        hechoAmodificar.updateWith(dto);

        hechoAmodificar = this.hechoRepository.save(hechoAmodificar);

        logger.info("Hecho (id={}) editado. \n{}", id, hechoAmodificar);
        return this.mapearDtoSalida(hechoAmodificar);

    }

    @Override
    public List<DtoOutPutHecho> findAll(){
        List<Hecho> hechos = this.hechoRepository.findAllByEliminado(false);
        return hechos.stream()
                .map(this::mapearDtoSalida)
                .collect(Collectors.toList());
    }//fijar dto salida

    @Override
    public Boolean eliminarHechoPorId(Long id) {
        try {
            Hecho hechoAModificar = this.obtenerHechoPorId(id);
            hechoAModificar.setEliminado(true);
            hechoRepository.save(hechoAModificar);
            logger.info("Hecho eliminado (id={})", id);
            return true;
        }
        catch (NoSuchElementException e) {
            logger.error("No existe un hecho con el id={}", id);
            return false;
        }
    }

    private DtoOutPutHecho mapearDtoSalida(Hecho h) {

        return DtoOutPutHecho.builder()
                .id(h.getId())
                .titulo(h.getTitulo())
                .descripcion(h.getDescripcion())
                .categoria(h.getCategoria())
                .multimedias(h.getRutas())
                .latitud(h.getLatitud())
                .longitud(h.getLongitud())
                .fecha_hecho(h.getFechaHecho())
                .id_usuarioOrigen(h.getIdUsuarioOrigen())
                .created_at(h.getFechaCreacion())
                .updated_at(h.getFechaUltimaEdicion())
                .build();
    }
    public Hecho instanciarHecho(DtoInputHecho dto,List<String> rutas) throws IOException {

        return Hecho.builder()
                .titulo(dto.getTitulo())
                .descripcion(dto.getDescripcion())
                .categoria(dto.getCategoria())
                .latitud(dto.getLatitud())
                .longitud(dto.getLongitud())
                .rutas(rutas)
                .fechaHecho(LocalDateTimeParser.parseToArgentina(dto.getFechaHecho()))
                .idUsuarioOrigen(dto.getId_UsuarioOrigen())
                .build();
    }
    private Hecho obtenerHechoPorId(Long id) {
        return hechoRepository.findByIdAndEliminado(id, false).orElseThrow(NoSuchElementException::new);
    }

    public List<String> guardarArchivos(List<MultipartFile> archivos) throws IOException {

        if (archivos.isEmpty() || archivos.stream()
                .allMatch(archivo ->
                    archivo.isEmpty() || archivo.getSize() == 0)
        ) {
            logger.info("No se encontraron archivos para guardar.");
            return new ArrayList<>();
        }



        Path uploadDir = Path.of(multimedia_carpeta_destino).toAbsolutePath().normalize();
        if (!uploadDir.isAbsolute()) {
            throw new IllegalArgumentException("La ruta configurada en app.storage.path no es absoluta: " + multimedia_carpeta_destino);
        }

        // si no existe, crea el directorio donde guardamos los archivos multimedia
        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
        }

        List<String> rutas = new ArrayList<>();

        var url_publica_multimedia = UriComponentsBuilder.newInstance()
                .scheme("http")
                .host(hostname)
                .port(server_port)
                .pathSegment(multimedia_basepath, "{file}");

        for (MultipartFile archivo : archivos) {
            try {
                String safeFileName = UUID.randomUUID() + "_" + archivo.getOriginalFilename(); // le da un nombre único a cada archivo --> evita overwriting de archivos existentes
                File archivoDestino = uploadDir.resolve(safeFileName).toFile();
                archivo.transferTo(archivoDestino); //guarda el archivo definitivamente
                rutas.add(url_publica_multimedia
                        .buildAndExpand(archivoDestino.getName())
                        .toUriString());
                logger.info("Archivo multimedia guardado: {}", archivoDestino.getAbsolutePath());
            } catch (Exception e) {
                logger.error("Error al guardar el archivo: {}", archivo.getOriginalFilename(), e);
            }
        }

        return rutas;
    }

}


