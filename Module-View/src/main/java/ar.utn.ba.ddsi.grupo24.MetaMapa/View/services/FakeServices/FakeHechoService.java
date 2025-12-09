/*
package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.FakeServices;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.*;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.IHechoService;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.Fuente.ESTATICA;

@Service
@Primary //Para que se use primero este y no el real.
@Profile("fake")
public class FakeHechoService implements IHechoService {

    public LocalDateTime date(int year, int month, int day, int hour, int minute) {
        return LocalDateTime.of(year, month, day, hour, minute);
    }

    @Override
    public Optional<HechoDTO> obtenerHechoById(Long id) {
        if (id == 1L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(1L)
                            .titulo("Incendio en Palermo")
                            .descripcion("Incendio en un edificio de oficinas en Palermo.")
                            .categoria("Emergencia")
                            .ubicacion(new UbicacionDTO(-34.583, -58.417))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo.png"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/test.gif"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Luis.jpeg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Perfil-Default.gif"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo4.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo5.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo6.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo7.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2022, 3, 2,0,0))
                            .fecha_acontecimiento(date(2022, 3, 2,0,0))
                            .build()
            );
        }

        if (id == 2L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(2L)
                            .titulo("Robo en Recoleta")
                            .descripcion("Robo en un local comercial de Recoleta.")
                            .categoria("Delito")
                            .ubicacion(new UbicacionDTO(-34.588, -58.398))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo2.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2025, 10, 20,0,0))
                            .fecha_acontecimiento(date(2024, 5, 15,0,0))
                            .build()
            );
        }

        if (id == 3L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(3L)
                            .titulo("Protesta en Congreso")
                            .descripcion("Marcha y manifestación frente al Congreso de la Nación.")
                            .categoria("Política")
                            .ubicacion(new UbicacionDTO(-34.608, -58.370))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo3.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2022, 4, 5,0,0))
                            .fecha_acontecimiento(date(2022, 4, 4,0,0))
                            .build()
            );
        }

        if (id == 4L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(4L)
                            .titulo("Accidente en la autopista")
                            .descripcion("Choque múltiple en la autopista Panamericana.")
                            .categoria("Tránsito")
                            .ubicacion(new UbicacionDTO(-34.500, -58.700))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo4.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2022, 5, 10,0,0))
                            .fecha_acontecimiento(date(2022, 5, 10,0,0))
                            .build()
            );
        }

        if (id == 5L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(5L)
                            .titulo("Festival de música en Palermo")
                            .descripcion("Concierto gratuito con bandas locales e internacionales.")
                            .categoria("Cultura")
                            .ubicacion(new UbicacionDTO(-34.585, -58.420))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo5.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2022, 6, 15,0,0))
                            .fecha_acontecimiento(date(2022, 6, 14,0,0))
                            .build()
            );
        }

        if (id == 6L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(6L)
                            .titulo("Inauguración de la estación de subte")
                            .descripcion("Nueva estación de subte en la línea B abierta al público.")
                            .categoria("Transporte")
                            .ubicacion(new UbicacionDTO(-34.609, -58.390))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo6.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2022, 6, 20,0,0))
                            .fecha_acontecimiento(date(2022, 6, 20,0,0))
                            .build()
            );
        }

        if (id == 7L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(7L)
                            .titulo("Corte de luz en Caballito")
                            .descripcion("Corte de suministro eléctrico que afectó varias cuadras.")
                            .categoria("Servicio")
                            .ubicacion(new UbicacionDTO(-34.618, -58.441))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo7.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2022, 7, 15,0,0))
                            .fecha_acontecimiento(date(2022, 7, 3,0,0))
                            .build()
            );
        }

        if (id == 8L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(8L)
                            .titulo("Reapertura de un parque histórico")
                            .descripcion("El parque volvió a abrir luego de una extensa remodelación.")
                            .categoria("Cultura")
                            .ubicacion(new UbicacionDTO(-34.560, -58.450))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo8.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2022, 8, 12,0,0))
                            .fecha_acontecimiento(date(2022, 8, 10,0,0))
                            .build()
            );
        }

        if (id == 9L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(9L)
                            .titulo("Movilización estudiantil")
                            .descripcion("Protesta de estudiantes en defensa de la educación pública.")
                            .categoria("Política")
                            .ubicacion(new UbicacionDTO(-34.599, -58.381))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo9.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2022, 9, 5,0,0))
                            .fecha_acontecimiento(date(2022, 9, 5,0,0))
                            .build()
            );
        }

        if (id == 10L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(10L)
                            .titulo("Feria gastronómica en Costanera")
                            .descripcion("Evento con foodtrucks y música en vivo.")
                            .categoria("Cultura")
                            .ubicacion(new UbicacionDTO(-34.612, -58.351))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo10.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2022, 10, 2,0,0))
                            .fecha_acontecimiento(date(2022, 10, 1,0,0))
                            .build()
            );
        }

        if (id == 11L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(11L)
                            .titulo("Corte de tránsito en Av. 9 de Julio")
                            .descripcion("Manifestación interrumpió el tránsito por varias horas.")
                            .categoria("Política")
                            .ubicacion(new UbicacionDTO(-34.609, -58.381))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Luis.jpeg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2022, 11, 11,0,0))
                            .fecha_acontecimiento(date(2022, 11, 10,0,0))
                            .build()
            );
        }

        if (id == 12L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(12L)
                            .titulo("Concierto en Teatro Colón")
                            .descripcion("Presentación de la Orquesta Sinfónica Nacional.")
                            .categoria("Cultura")
                            .ubicacion(new UbicacionDTO(-34.601, -58.383))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2022, 12, 15,0,0))
                            .fecha_acontecimiento(date(2022, 12, 14,0,0))
                            .build()
            );
        }

        if (id == 13L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(13L)
                            .titulo("Obra en construcción en Belgrano")
                            .descripcion("Avance de una nueva torre residencial en Belgrano.")
                            .categoria("Urbanismo")
                            .ubicacion(new UbicacionDTO(-34.563, -58.456))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo10.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo11.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2023, 1, 10,0,0))
                            .fecha_acontecimiento(date(2023, 1, 10,0,0))
                            .build()
            );
        }

        if (id == 14L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(14L)
                            .titulo("Corte de luz en Caballito")
                            .descripcion("Vecinos reportaron cortes de luz durante la tarde.")
                            .categoria("Servicios")
                            .ubicacion(new UbicacionDTO(-34.618, -58.437))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo12.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2023, 2, 18,0,0))
                            .fecha_acontecimiento(date(2023, 2, 9,0,0))
                            .build()
            );
        }

        if (id == 15L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(15L)
                            .titulo("Evento tecnológico en Puerto Madero")
                            .descripcion("Conferencia anual de innovación y startups.")
                            .categoria("Tecnología")
                            .ubicacion(new UbicacionDTO(-34.608, -58.362))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo13.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo14.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo15.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2023, 3, 20,0,0))
                            .fecha_acontecimiento(date(2023, 3, 19,0,0))
                            .build()
            );
        }

        if (id == 16L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(16L)
                            .titulo("Desfile artístico en Corrientes")
                            .descripcion("Desfile callejero con artistas independientes.")
                            .categoria("Cultura")
                            .ubicacion(new UbicacionDTO(-34.603, -58.392))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo16.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2023, 4, 7,0,0))
                            .fecha_acontecimiento(date(2023, 4, 4,0,0))
                            .build()
            );
        }

        if (id == 17L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(17L)
                            .titulo("Feria de adopción en Parque Centenario")
                            .descripcion("Jornada de adopción de mascotas con refugios locales.")
                            .categoria("Comunidad")
                            .ubicacion(new UbicacionDTO(-34.606, -58.446))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo17.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo18.avif")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2023, 5, 20,0,0))
                            .fecha_acontecimiento(date(2023, 5, 15,0,0))
                            .build()
            );
        }

        if (id == 18L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(18L)
                            .titulo("Taller gratuito de fotografía")
                            .descripcion("Curso introductorio realizado en un centro cultural local.")
                            .categoria("Educación")
                            .ubicacion(new UbicacionDTO(-34.586, -58.410))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo19.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo15.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo14.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo10.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo7.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2023, 6, 25,0,0))
                            .fecha_acontecimiento(date(2023, 6, 2,0,0))
                            .build()
            );
        }

        if (id == 19L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(19L)
                            .titulo("Presentación de libro en librería local")
                            .descripcion("Autor reconocida presenta su última obra.")
                            .categoria("Cultura")
                            .ubicacion(new UbicacionDTO(-34.597, -58.397))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo20.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2023, 7, 11,0,0))
                            .fecha_acontecimiento(date(2023, 7, 8,0,0))
                            .build()
            );
        }

        if (id == 20L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(20L)
                            .titulo("Competencia de skate en Costanera Sur")
                            .descripcion("Jóvenes compiten en circuito armado para el evento.")
                            .categoria("Deporte")
                            .ubicacion(new UbicacionDTO(-34.629, -58.355))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo21.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo22.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2023, 8, 30,0,0))
                            .fecha_acontecimiento(date(2023, 8, 20,0,0))
                            .build()
            );
        }

        if (id == 21L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(21L)
                            .titulo("Jornada de reforestación")
                            .descripcion("Voluntarios plantaron más de 200 árboles en la zona.")
                            .categoria("Medio Ambiente")
                            .ubicacion(new UbicacionDTO(-34.545, -58.468))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo3.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo9.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2023, 9, 15,0,0))
                            .fecha_acontecimiento(date(2023, 9, 11,0,0))
                            .build()
            );
        }

        if (id == 22L) {
            return Optional.of(
                    HechoDTO.builder()
                            .id(22L)
                            .titulo("Demostración de robótica en escuela técnica")
                            .descripcion("Estudiantes presentan proyectos de robótica y automatización.")
                            .categoria("Educación")
                            .ubicacion(new UbicacionDTO(-34.620, -58.440))
                            .paths_multimedia(List.of(
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo11.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo4.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo15.jpg"),
                                    new MultimediaDTO(TipoMultimedia.IMAGEN, "/media/Ejemplo23.jpg")
                            ))
                            .fuente(ESTATICA)
                            .fecha_carga(date(2023, 10, 10,0,0))
                            .fecha_acontecimiento(date(2023, 10, 9,0,0))
                            .build()
            );
        }


        return Optional.empty();
    }

    @Override
    public void enviarNuevoHecho(HechoInputDTO hechoDTO, List<MultipartFile> archivos) throws IOException {
    }


    public HechosPaginadaDTO obtenerTodosLosHechos(Integer page, Integer per_page, String sort) {
        List<HechoDTO> hechos = List.of(
                obtenerHechoById(1L).get(),
                obtenerHechoById(2L).get(),
                obtenerHechoById(3L).get(),
                obtenerHechoById(4L).get(),
                obtenerHechoById(5L).get(),
                obtenerHechoById(6L).get(),
                obtenerHechoById(7L).get(),
                obtenerHechoById(8L).get(),
                obtenerHechoById(9L).get(),
                obtenerHechoById(10L).get(),
                obtenerHechoById(11L).get(),
                obtenerHechoById(12L).get(),
                obtenerHechoById(13L).get(),
                obtenerHechoById(14L).get(),
                obtenerHechoById(15L).get(),
                obtenerHechoById(16L).get(),
                obtenerHechoById(17L).get(),
                obtenerHechoById(18L).get(),
                obtenerHechoById(19L).get(),
                obtenerHechoById(20L).get(),
                obtenerHechoById(21L).get(),
                obtenerHechoById(22L).get()
        );

        // 👉 Ajustado al orden y tipos del record HechosPaginadaDTO
        return new HechosPaginadaDTO(
                1,             // current_page
                hechos,        // data
                false,         // hasPrev
                false,         // hasNext
                1,             // total_pages
                hechos.size(), // page_size
                (long) hechos.size() // total_items
        );
    }
}
*/
