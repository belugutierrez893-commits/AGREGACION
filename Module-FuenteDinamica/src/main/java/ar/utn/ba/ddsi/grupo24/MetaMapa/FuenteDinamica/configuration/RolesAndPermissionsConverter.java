package ar.utn.ba.ddsi.grupo24.MetaMapa.FuenteDinamica.configuration;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Collectors;


public class RolesAndPermissionsConverter implements Converter<Jwt, Collection<GrantedAuthority>> {

    @Override
    public Collection<GrantedAuthority> convert(Jwt jwt) {
        Collection<String> authorities = new ArrayList<>();

        // Roles
        Object rolesClaim = jwt.getClaim("https://metamapa.com/roles");
        if (rolesClaim instanceof Collection<?>) {
            ((Collection<?>) rolesClaim).forEach(role -> {
                if (role != null) {
                    authorities.add("ROLE_" + role.toString());
                }
            });
        }

        // Permissions
        Object permissionsClaim = jwt.getClaim("permissions");
        if (permissionsClaim instanceof Collection<?>) {
            ((Collection<?>) permissionsClaim).forEach(perm -> {
                if (perm != null) {
                    authorities.add(perm.toString());
                }
            });
        }

        return authorities.stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toCollection(ArrayList::new));
    }
}