package ar.utn.ba.ddsi.grupo24.MetaMapa.View.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.*;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.IHechoService;
import lombok.RequiredArgsConstructor;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.IColeccionService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final IHechoService hechoService;
    private final IColeccionService coleccionService;

    @GetMapping("/")
    public String landing(RedirectAttributes redirectAttributes, Model model) {
        model.addAttribute("titulo", "MetaMapa");

        try{
            List<ColeccionDTO> colecciones = coleccionService.buscarColeccionesPaginado(0, 10, 20).data();
            model.addAttribute("colecciones", colecciones);
            /*Hechos random para minimapa*/
            List<HechoDTO> hechos = new ArrayList<>();

            for (long i = 0; i < 23; i++) {
                hechoService.obtenerHechoById(i).ifPresent(hechos::add);
            }

            model.addAttribute("hechos", hechos);
            return "LandingPage/LandingPage";
        }
        catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("mensaje", "Se produjo un error al intentar establecer una conexión con el servidor");
            return "redirect:/500";
        }
    }

    @GetMapping("/home")
    public String home() {
        return "redirect:/";
    }

    @GetMapping("/mapa")
    public String mapa(Model model, @AuthenticationPrincipal OidcUser principal) {

        if (principal != null) {
            model.addAttribute("profile", principal.getClaims());
        }
        
        model.addAttribute("titulo", "Mapa");

        List<HechoDTO> hechos = new ArrayList<>();

        for (long i = 0; i < 11; i++) {
            hechoService.obtenerHechoById(i).ifPresent(hechos::add);
        }

        model.addAttribute("hechos", hechos);
        return "Mapa/Mapa";
    }
}