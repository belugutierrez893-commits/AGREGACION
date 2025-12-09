package ar.utn.ba.ddsi.grupo24.MetaMapa.Agregacion.configs;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Setter
@Getter
@Component
@ConfigurationProperties(prefix = "fuente")
public class FuenteProperties {

    private FuenteConfig estatica;
    private FuenteConfig dinamica;
    private FuenteProxy proxy;

    @Setter @Getter
    public static class FuenteConfig {
        private String baseUrl;
        private String uriHechos;
    }

    @Getter @Setter
    public static class FuenteProxy extends FuenteConfig {
        private String uriColecciones;
    }
}
