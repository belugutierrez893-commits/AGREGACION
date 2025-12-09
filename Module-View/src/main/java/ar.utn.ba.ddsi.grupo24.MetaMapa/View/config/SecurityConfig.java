package ar.utn.ba.ddsi.grupo24.MetaMapa.View.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.authority.mapping.GrantedAuthoritiesMapper;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.oidc.web.logout.OidcClientInitiatedLogoutSuccessHandler;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.reactive.function.client.ServletOAuth2AuthorizedClientExchangeFilterFunction;
import org.springframework.security.oauth2.core.oidc.user.OidcUserAuthority;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@EnableMethodSecurity
@Configuration
public class SecurityConfig {

    private final ClientRegistrationRepository clientRegistrationRepository;

    public SecurityConfig(ClientRegistrationRepository clientRegistrationRepository) {
        this.clientRegistrationRepository = clientRegistrationRepository;
    }
    @Value("${auth.namespace}")
    private String namespace;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth

                        //Acá agregar las urls que piden autentificación.
                        .requestMatchers("/administracion/**",
                                "/perfil/**").authenticated()
                        // El resto por default vienen públicas.
                        .anyRequest().permitAll()
                )
                // Para que permita loguear usuarios y gestiones las sesiones
                // Además se le agrega un mapper para agregarle los roles y permisos
                .oauth2Login(oauth2 -> {
                    oauth2.userInfoEndpoint(userInfo -> {
                        userInfo.userAuthoritiesMapper(userAuthoritiesMapper());
                    });
                })
                // Para que además se comporte como un cliente que le puede enviar request autenticadas los servicios
                .oauth2Client(Customizer.withDefaults())
                .logout(logout -> logout
                        .logoutSuccessHandler(oidcLogoutSuccessHandler()));

        return http.build();
    }

    private LogoutSuccessHandler oidcLogoutSuccessHandler() {
        OidcClientInitiatedLogoutSuccessHandler oidcLogoutSuccessHandler =
                new OidcClientInitiatedLogoutSuccessHandler(this.clientRegistrationRepository);

        // Sets the location that the End-User's User Agent will be redirected to
        // after the logout has been performed at the Provider
        oidcLogoutSuccessHandler.setPostLogoutRedirectUri("{baseUrl}");

        return oidcLogoutSuccessHandler;
    }

    // Útil para usar clientes web que tenga el header de autenticación. Refresca el token automáticamente
    @Bean
    public WebClient webClient(OAuth2AuthorizedClientManager authorizedClientManager) {
        var oauth2Client = new ServletOAuth2AuthorizedClientExchangeFilterFunction(authorizedClientManager);

        // usa el usuario autenticado por defecto en las peticiones
        oauth2Client.setDefaultOAuth2AuthorizedClient(true);

        return WebClient.builder()
                .apply(oauth2Client.oauth2Configuration())
                .build();
    }

    // Agrega los roles y permisos al usuario
    @Bean
    public GrantedAuthoritiesMapper userAuthoritiesMapper() {
        return (authorities) -> {
            Set<GrantedAuthority> mappedAuthorities = new HashSet<>();

            authorities.forEach(authority -> {
                // Mantenemos la autoridad original (ej: SCOPE_openid, etc.)
                mappedAuthorities.add(authority);

                if (authority instanceof OidcUserAuthority oidcAuth) {
                    Map<String, Object> attributes = oidcAuth.getAttributes();

                    // 1. ROLES
                    Object rolesClaim = attributes.get(namespace + "/roles");
                    if (rolesClaim instanceof Collection<?>) {
                        ((Collection<?>) rolesClaim).forEach(role -> {
                            if (role != null) {
                                mappedAuthorities.add(new SimpleGrantedAuthority("ROLE_" + role));
                            }
                        });
                    }

                    // 2. PERMISSIONS
                    Object permissionsClaim = attributes.get(namespace + "/permissions");
                    if (permissionsClaim instanceof Collection<?>) {
                        ((Collection<?>) permissionsClaim).forEach(perm -> {
                            if (perm != null) {
                                mappedAuthorities.add(new SimpleGrantedAuthority(perm.toString()));
                            }
                        });
                    }
                }
            });

            return mappedAuthorities;
        };
    }
}
