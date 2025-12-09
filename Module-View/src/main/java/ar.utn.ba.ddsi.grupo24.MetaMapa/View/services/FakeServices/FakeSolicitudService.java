package ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.FakeServices;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.SolicitudDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.EstadoSolicitud;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.ISolicitudService;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Primary
@Profile("fake")
public class FakeSolicitudService implements ISolicitudService {
    public List<SolicitudDTO> obtenerSolicitudes() {
        List<SolicitudDTO> solicitudes = new ArrayList<>();

        solicitudes.add(new SolicitudDTO(
                "Información duplicada del hecho",
                1L,
                EstadoSolicitud.PENDIENTE,
                101L,
                "Granizo en Bahía Blanca"
        ));

        solicitudes.add(new SolicitudDTO(
                "El hecho ya fue eliminado anteriormente",
                2L,
                EstadoSolicitud.PENDIENTE,
                102L,
                "Corte de luz en CABA"
        ));

        solicitudes.add(new SolicitudDTO(
                "Contenido inapropiado",
                3L,
                EstadoSolicitud.RECHAZADA,
                103L,
                "Manifestaciones en Córdoba"
        ));

        solicitudes.add(new SolicitudDTO(
                "El hecho contiene información falsa según medios verificados",
                4L,
                EstadoSolicitud.PENDIENTE,
                104L,
                "Inundación en Rosario"
        ));

        solicitudes.add(new SolicitudDTO(
                "El contenido viola las normas de la comunidad",
                5L,
                EstadoSolicitud.ACEPTADA,
                105L,
                "Accidente múltiple en Panamericana"
        ));

        solicitudes.add(new SolicitudDTO(
                "Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala,Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala,  Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala," +
                        "Llmarse Nickie Nicol es como llamarse Tralalero Tralala, Llmarse Nickie Nicol es como llamarse Tralalero Tralala,",
                10L,
                EstadoSolicitud.ACEPTADA,
                105L,
                "Accidente múltiple en Panamericana"
        ));

        return solicitudes;
    }
}
