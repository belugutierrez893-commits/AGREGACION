package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.impl;

import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.entities.Hecho;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.repositories.IHechosRepositoryJPA;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.models.repositories.projections.HechoView;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.IFuentesService;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.Archivo;
import ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteEstatica.services.lectores.Lectores;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Stream;

@Service
/*
* Este Service se encarga de manejar el guardado correcto
* de archivos que contienen "Hechos" a nuestro Sistema.
* */
@RequiredArgsConstructor
public class FuentesService implements IFuentesService {

    private static final Logger logger = LoggerFactory.getLogger(FuentesService.class);
    private final IHechosRepositoryJPA hechosRepository;

    @Value("${app.storage.path}")
    private String carpetaFuentesPath;


    @Override
    public List<Archivo> encontrarArchivosSoportados() throws IOException {
        Path directorio = Paths.get(this.carpetaFuentesPath);
        logger.info("\u001B[36mComenzando búsqueda de archivos soportados en path: {} \u001B[0m", directorio.toAbsolutePath());
        try (Stream<Path> paths = Files.walk(directorio)) { // walk = recorre todos los archivos y carpetas dentro del path
            return paths
                    .filter(Files::isRegularFile)
                    .map(Archivo::new)
                    .filter(Archivo::estaSoportado)
                    .toList();
        }
    }

    @Override
    public Flux<Hecho> extraerHechosDeLasFuentes() throws IOException {
        return Flux.fromIterable(this.encontrarArchivosSoportados())
                .parallel()
                .runOn(Schedulers.parallel())
                .flatMap(archivo ->
                        Flux.defer(() -> {
                            try {
                                return Flux.fromIterable(archivo.obtenerHechos());   // puede lanzar IOException
                            } catch (IOException e) {
                                return Flux.error(e);             // lo convertimos a error reactivo
                            }
                        })
                )
                .sequential();

//        List<Archivo> listaArchivos = this.encontrarArchivosSoportados();
//        return listaArchivos.stream()
//                .map(archivo -> {
//                    try {
//                        return archivo.obtenerHechos();
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//                })
//                .flatMap(List::stream).toList();
    }

    public Mono<Void> subirArchivo(MultipartFile file) {
        return guardarArchivo(file)
                .flatMapMany(this::extraerHechos)
                .collectList()
                .publishOn(Schedulers.boundedElastic())
//                .mapNotNull(lista -> {
//                    compararConHechosExistentesYPersistir(lista).subscribe();
//                    return null;
//                })
                .map(hechosRepository::saveAll)
                .then();
    }

    private Mono<Boolean> compararConHechosExistentesYPersistir(List<Hecho> listaHechosNuevos) {
        return Mono.fromCallable(() -> {

            logger.info("Cantidad de hechos nuevos a guardar: {}", listaHechosNuevos.size());

            // Los hechos existentes que vienen de Vista (id, titulo)
            List<HechoView> existentes = hechosRepository.findAllHechosReducidos();
            logger.info("Cantidad de hechos existentes: {}", existentes.size());

            // Indexar por título para acceso O(1)
            Map<String, HechoView> mapa = new HashMap<>(existentes.size());
            for (HechoView hv : existentes) {
                if (hv.getTitulo() != null) {
                    mapa.put(hv.getTitulo(), hv);
                }
            }

            int total_actualizaciones = 0;

            // Comparar y asignar ID donde corresponda
            for (Hecho nuevo : listaHechosNuevos) {
                String titulo = nuevo.getTitulo();
                if (titulo == null) continue;

                HechoView viejo = mapa.get(titulo);

                if (viejo != null) {
                    // Esto provoca un UPDATE en vez de INSERT
                    nuevo.setId(viejo.getId());
                    total_actualizaciones++;
                }
            }

            logger.info(
                    "Se han actualizado {} de {} hechos.",
                    total_actualizaciones, listaHechosNuevos.size()
            );

            // Spring Data JPA hace:
            // - UPDATE si nuevo.id != null
            // - INSERT si nuevo.id == null
            var res = hechosRepository.saveAll(listaHechosNuevos);

            return !res.isEmpty();
        }).subscribeOn(Schedulers.boundedElastic());
    }

//
//    private Mono<Boolean> compararConHechosExistentesYPersistir(List<Hecho> listaHechosNuevos) {
//        return Mono.fromCallable(() -> {
//            logger.info("Cantidad de hechos nuevos a guardar: {}", listaHechosNuevos.size());
//            List<HechoView> existentes = hechosRepository.findAllHechosReducidos();
//            logger.info("Cantidad de hechos existentes: {}", existentes.size());
//
//            // Crear un mapa rápido: título → view existente
//            Map<String, HechoView> mapa = new HashMap<>(existentes.size());
//            for (HechoView hv : existentes) {
//                if (hv.getTitulo() != null) {
//                    mapa.put(hv.getTitulo(), hv);
//                }
//            }
//            int total_actualizaciones = 0;
//            // Comparación O(1)
//            for (Hecho nuevo : listaHechosNuevos) {
//                String titulo = nuevo.getTitulo();
//                if (titulo == null) continue;
//
//                HechoView existente = mapa.get(titulo);
//                if (existente != null) {
//                    nuevo.setId(existente.getId());
//                    total_actualizaciones++;
//                }
//            }
//
//            logger.info(
//                    "Se han actualizado {} de {} hechos.",
//                    total_actualizaciones,
//                    listaHechosNuevos.size()
//            );
//
//            var res = hechosRepository.saveAll(listaHechosNuevos);
//            return !res.isEmpty();
//        });
//    }

    private String generarClave(Hecho h) {
        // Usa los campos que esLoMismo() compara
        return h.getTitulo() ;
    }


    private Flux<Hecho> extraerHechos(File file) {
        return Mono.just(file.getPath())
                .map(Path::of)
                .map(Archivo::new)
                .flatMapMany(archivo -> {
                    try {
                        return Flux.fromIterable(archivo.obtenerHechos());
                    } catch (IOException e) {
                        return Flux.error(e);
                    }
                });
    }

    private Mono<File> guardarArchivo(MultipartFile file) {
        Path uploadDir = Paths.get(carpetaFuentesPath).toAbsolutePath().normalize();
        if (!uploadDir.isAbsolute()) {
            return Mono.error(new IllegalArgumentException("La ruta configurada en app.storage.path no es absoluta: " + carpetaFuentesPath));
        }

        return Mono.fromCallable(() -> {
            // si no existe, crea el directorio donde guardamos los archivos multimedia
            if (!Files.exists(uploadDir)) {
                Files.createDirectories(uploadDir);
            }

            String safeFileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename(); // nombre único para evitar overwrites
            File archivoDestino = uploadDir.resolve(safeFileName).toFile();
            file.transferTo(archivoDestino);
            return archivoDestino;
        }).subscribeOn(Schedulers.boundedElastic());
    }

    public Set<String> getArchivosSoportados(){
        return Lectores.extensionesSoportadas();
    }

}
