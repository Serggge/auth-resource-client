package ru.serggge.config.jwt;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class JwtAuthenticationConverter implements Converter<Jwt, CustomJwtAuthenticationToken> {

    @Override
    public CustomJwtAuthenticationToken convert(Jwt source) {
        String priority = String.valueOf(source.getClaims().get("priority"));
        String authorities = String.valueOf(source.getClaims().get("authorities"));
        Set<SimpleGrantedAuthority> authoritiesSet = Arrays.stream(authorities.split(","))
                                                    .map(SimpleGrantedAuthority::new)
                                                    .collect(Collectors.toSet());
        return new CustomJwtAuthenticationToken(source, authoritiesSet, priority);
    }
}
