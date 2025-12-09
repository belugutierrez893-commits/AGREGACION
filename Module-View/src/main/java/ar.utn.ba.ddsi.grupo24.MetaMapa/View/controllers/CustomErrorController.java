package ar.utn.ba.ddsi.grupo24.MetaMapa.View.controllers;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model,  @AuthenticationPrincipal OidcUser principal) {

        if (principal != null) {
            model.addAttribute("profile", principal.getClaims());
        }

        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);

        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());

            if (statusCode == HttpStatus.NOT_FOUND.value()) {
                model.addAttribute("titulo", "Página no encontrada");
                return "Errors/404";
            }

            // TODO: Si querés manejar error 500
            if (statusCode == HttpStatus.INTERNAL_SERVER_ERROR.value()) {
                model.addAttribute("titulo", "Error interno");
                return "Errors/500";
            }
        }

        System.out.println("Te soy honesto, no sé qué pasó, ya rompiste todo.");

        // Error genérico 500
        String statusString = status != null ? request.toString() : "";
        model.addAttribute("mensaje", "Error: " + statusString);
        return "Errors/500";
    }

    @GetMapping("/500")
    public String internalError(Model model) {
        model.addAttribute("titulo", "Error interno");
        return "Errors/500";
    }

}
