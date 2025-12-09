package ar.utn.ba.ddsi.grupo24.MetaMapa.View.controllers;

import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.*;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.dtos.HechoDTO;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.exceptions.NotFoundException;
import ar.utn.ba.ddsi.grupo24.MetaMapa.View.services.IColeccionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class ColeccionController {

    private final IColeccionService coleccionService;

    @GetMapping("/colecciones")
    public String buscar(Model model,
                         RedirectAttributes redirectAttributes,
                         @RequestParam("page") Optional<Integer> page,
                         @RequestParam("size") Optional<Integer> size,
                         @AuthenticationPrincipal OidcUser principal) {

        if (principal != null) {
            model.addAttribute("profile", principal.getClaims());
        }
        Integer currentPage = page.orElse(1); // Fijarse de dónde comienzan las páginas
        Integer pageSize = size.orElse(5);

        try {
            Integer cantidadHechosEnCard = 3;
            ColeccionPaginadoDTO dto = coleccionService.buscarColeccionesPaginado(currentPage - 1, pageSize, cantidadHechosEnCard);

            model.addAttribute("titulo", "Resultados");
            model.addAttribute("PaginaColeccion", dto);
            model.addAttribute("numerosDePagina", coleccionService.listaNumerosDePaginas(dto, 2));

            return "Coleccion/Colecciones";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Se produjo un error buscando las colecciones");
            return "redirect:/500";
        }
    }

    @GetMapping("/coleccion/{handle}")
    public String verColeccion(Model model, @PathVariable String handle, RedirectAttributes redirectAttributes,
                               @RequestParam(defaultValue = "false", name = "navegacion_curada") Boolean navegacion_curada,
                               @AuthenticationPrincipal OidcUser principal) {

        if (principal != null) {
            model.addAttribute("profile", principal.getClaims());
        }

        var opt = coleccionService.obtenerColeccionByHandle(handle);

        if (opt.isPresent()) {
            ColeccionDTO coleccion = opt.get();
            List<HechoDTO> hechos = coleccionService.obtenerHechosDeColeccion(handle, navegacion_curada);
            model.addAttribute("handle", handle);
            model.addAttribute("coleccion", coleccion);
            model.addAttribute("hechos", hechos); // lista de hechos para el for each.
            model.addAttribute("hechosVacios", Collections.emptyList());

            return "Coleccion/Coleccion";
        } else {
            redirectAttributes.addFlashAttribute("mensaje", "No se encontró la colección con handle " + handle);
            return "redirect:/404";
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/coleccion/{handle}/eliminar")
    public String eliminarColeccion(@PathVariable String handle, RedirectAttributes redirectAttributes) {

        try {
            coleccionService.eliminarColeccion(handle);
            return "redirect:/colecciones";

        } catch (NotFoundException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            return "redirect:/404";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            return "redirect:/500";
        }

    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/colecciones/nuevo")
    public String crearColeccion(Model model) {
        ColeccionOutputDTO coleccionDto = new ColeccionOutputDTO();
        coleccionDto.setAlgoritmoDeConsenso(null);
        List<String> categorias = coleccionService.obtenerCategorias();

        model.addAttribute("coleccionDto", coleccionDto);
        model.addAttribute("todasLasFuentes", Fuente.values());
        model.addAttribute("todosLosAlgoritmosDeConsenso", AlgoritmoDeConsenso.values());
        model.addAttribute("paises", List.of());
        model.addAttribute("provincias", List.of());
        model.addAttribute("localidades", List.of());
        model.addAttribute("categorias", categorias);
        return "Coleccion/CrearColeccion";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/colecciones/crear")
    public String crearColeccion(@ModelAttribute("coleccionDto") ColeccionOutputDTO coleccionDto) {
        try {
            ColeccionDTO dto = coleccionService.crearColeccion(coleccionDto);
            return "redirect:/coleccion/" + dto.handle();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return "redirect:/";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/coleccion/{handle}/editar")
    public String editarColeccion(@PathVariable String handle,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        try {
            ColeccionDTO coleccionDto = coleccionService.obtenerColeccionByHandle(handle).orElseThrow();
            System.out.println("El título es: ");
            System.out.println(coleccionDto.criteriosPertenencia().getTitulo());
            List<String> categorias = coleccionService.obtenerCategorias();

            model.addAttribute("handle", handle);
            model.addAttribute("coleccionDto", coleccionDto);
            model.addAttribute("todasLasFuentes", Fuente.values());
            model.addAttribute("todosLosAlgoritmosDeConsenso", AlgoritmoDeConsenso.values());
            model.addAttribute("paises", List.of());
            model.addAttribute("provincias", List.of());
            model.addAttribute("localidades", List.of());
            model.addAttribute("categorias", categorias);

            return "/Coleccion/EditarColeccion";
        } catch (NoSuchElementException e) {

            redirectAttributes.addFlashAttribute("mensaje", "No se encontró la colección con handle " + handle);
            return "redirect:/404";
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return  "redirect:/500";
        }
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/coleccion/{handle}/actualizar")
    public String actualizarColeccion(@PathVariable String handle,
                                      @ModelAttribute("coleccionDto") ColeccionOutputDTO coleccionDto,
                                      RedirectAttributes redirectAttributes) {
        try {
            ColeccionDTO dto = coleccionService.actualizarColeccion(handle, coleccionDto);
            return "redirect:/coleccion/" + dto.handle();

        } catch (NotFoundException e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            return "redirect:/404";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", e.getMessage());
            return "redirect:/500";
        }
    }
}
