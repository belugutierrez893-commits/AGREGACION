package ar.utn.ba.ddsi.grupo24.MetaMapa.View.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.*;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.IColeccionService;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.IHechoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

@Controller
@RequiredArgsConstructor
public class HechoController {

    private final IHechoService hechoService;
    private final IColeccionService coleccionService;

    @GetMapping("/hecho/{id}")
    public String verHecho(Model model, @PathVariable Long id, RedirectAttributes redirectAttributes,  @AuthenticationPrincipal OidcUser principal) {

        if (principal != null) {
            model.addAttribute("profile", principal.getClaims());
        }

        var opt = hechoService.obtenerHechoById(id);
        if (opt.isPresent()) {

            //Creo Lista con el hecho solo porque el fragment del mapa recibe una lista de HechosDTO.
            List<HechoDTO> hechos = new ArrayList<>();
            hechoService.obtenerHechoById(id).ifPresent(hechos::add);
            HechoDTO dto = opt.get();
            model.addAttribute("hecho", dto);
            model.addAttribute("titulo", dto.titulo());
            model.addAttribute("hechos", hechos);

            return "Hecho/Hecho";
        }
        else {
            redirectAttributes.addFlashAttribute("mensaje", "No se encontró el hecho con id " + id);
            return "redirect:/404";
        }
    }

    @GetMapping("/agregar-hecho")
    public String agregar (@RequestParam(required = false) Boolean modalMapa, Model model, @AuthenticationPrincipal OidcUser principal){

        if (principal != null) {
            model.addAttribute("profile", principal.getClaims());
        }

        model.addAttribute("titulo", "Agregar Hecho");
        model.addAttribute("abrirModalMapa", modalMapa != null && modalMapa);

        return "OpcionesDeUsuario/AgregarHecho";
    }

    @PostMapping("/agregar-hecho/guardar")
    public String guardarHecho(
            @ModelAttribute HechoInputDTO hechoDTO,
            @RequestParam(value = "archivos", required = false) List<MultipartFile> archivos,
            Model model) {
        try{
            this.hechoService.enviarNuevoHecho(hechoDTO, archivos);

            return "redirect:/agregar-hecho";
        }
        catch (Exception e){
            return "redirect:/404";
        }


    }

    @GetMapping("/hecho/{id}/editar")
    public String editarColeccion(@PathVariable Long id,
                                  Model model,
                                  RedirectAttributes redirectAttributes,
                                  @AuthenticationPrincipal OidcUser principal,
                                  @RequestParam(required = false) Boolean modalMapa) {

        if (principal != null) {
            model.addAttribute("profile", principal.getClaims());
        }

        try {
            HechoDTO hechoDto = hechoService.obtenerHechoById(id).orElseThrow();

            model.addAttribute("handle", id);
            model.addAttribute("hechoDto", hechoDto);
            model.addAttribute("hechos", List.of(hechoDto));
            model.addAttribute("abrirModalMapa", modalMapa != null && modalMapa);

            return "Hecho/EditarHecho";
        } catch (NoSuchElementException e) {

            redirectAttributes.addFlashAttribute("mensaje", "No se encontró el hecho con id " + id);
            return "redirect:/404";
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return  "redirect:/500";
        }
    }

    @PostMapping("/hecho/{id}/editar/guardar")
    public String guardarHecho(@ModelAttribute HechoDTO hechoDto,
                               @PathVariable Long id) {
        hechoService.actualizarHecho(hechoDto, id);
        return "redirect:/hecho/" + id;
    }

}

