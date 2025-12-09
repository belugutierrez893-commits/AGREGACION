package ar.utn.ba.ddsi.grupo24.MetaMapa.View.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.ColeccionDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.HechoDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.SolicitudDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.IColeccionService;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.IHechoService;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.ISolicitudService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class SesionController {

    private final ISolicitudService solicitudService;
    private final IHechoService hechoService;
    private final IColeccionService coleccionService;
    @Value("${auth.namespace}")
    private String namespace;

    @GetMapping("/iniciar-sesion")
    public String iniciarSesion(Model model) {
        model.addAttribute("titulo", "Iniciar Sesión");
        return "Sesion/InicioSesion";
    }

    @GetMapping("/registrarse")
    public String registrarse(Model model) {
        model.addAttribute("titulo", "Resgistrarse");
        return "Sesion/Registro";
    }

    @PostMapping("/cerrar-sesion")
    public String cerrarSesion(RedirectAttributes redirectAttributes) {
//        redirectAttributes.addFlashAttribute("mensaje", "Sesión cerrada exitosamente.");
        // TODO: Pensarlo mejor.
        return "redirect:/iniciar-sesion";
    }

    @GetMapping("/administracion")
    public String interfazAdministrador(Model model) {
        model.addAttribute("titulo", "Administrador");

        List<SolicitudDTO> solicitudes = solicitudService.obtenerSolicitudes();
        model.addAttribute("solicitudes", solicitudes);

        // Crear lista de hechos fake
        List<HechoDTO> hechos = List.of(
                        hechoService.obtenerHechoById(1L).orElse(null),
                        hechoService.obtenerHechoById(2L).orElse(null),
                        hechoService.obtenerHechoById(3L).orElse(null),
                        hechoService.obtenerHechoById(4L).orElse(null)
                ).stream()
                .filter(h -> h != null) // elimina posibles nulls
                .toList();

        model.addAttribute("hechos", hechos);

        List<ColeccionDTO> colecciones = coleccionService.buscarColeccionesPaginado(0, 10, 20).data();
        model.addAttribute("colecciones", colecciones);

        return "OpcionesDeUsuario/Administrador";
    }

    @GetMapping("/perfil")
    public String perfil(Model model, @AuthenticationPrincipal OidcUser user) {

        if (user != null) {
            model.addAttribute("profile", user.getClaims());

            String createdAtWithoutParse = user.getAttribute(namespace + "/created_at");
            if (createdAtWithoutParse != null) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                String created_at = ZonedDateTime.parse(createdAtWithoutParse)
                        .withZoneSameInstant(ZoneId.of("America/Argentina/Buenos_Aires"))
                        .format(formatter);
                model.addAttribute("created_at", created_at);
            }
        }

        model.addAttribute("titulo", "Perfil");

        String id = user.getSubject();
        List<HechoDTO> hechos = hechoService.obtenerHechosByIdUsuario(id);

        model.addAttribute("hechos", hechos);

        // Crear lista de solicitudes fake
        List<SolicitudDTO> solicitudes = solicitudService.obtenerSolicitudes();

        model.addAttribute("solicitudes",solicitudes);

        return "OpcionesDeUsuario/Perfil";
    }

}
