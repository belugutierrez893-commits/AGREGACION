package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${app.storage.path}")
    private String multimedia_carpeta_destino;

    @Value("${app.multimedia.endpoint}")
    private String multimedia_URI;


    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) { /// EXPONE AUTOMÁTICAMENTE LOS ARCHIVOS MULTIMEDIA
        registry.addResourceHandler("/"+multimedia_URI+"/**")
                .addResourceLocations("file:"+multimedia_carpeta_destino);
    }
}
