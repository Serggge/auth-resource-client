package ru.serggge.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import ru.serggge.config.jwt.JwtAuthenticationConverter;

@Configuration
@RequiredArgsConstructor
public class ResourceServerSecurityConfig {

    @Value("${keySetURI}")
    private String keySetUri;
    private final JwtAuthenticationConverter jwtAuthenticationConverter;

    @Bean
    public SecurityFilterChain configure(HttpSecurity http) throws Exception {
        http
                .oauth2ResourceServer(customizer -> customizer
                        .jwt(jwt -> jwt
                                .jwkSetUri(keySetUri)
                                .jwtAuthenticationConverter(jwtAuthenticationConverter)))
                .authorizeHttpRequests(authorize ->
                        authorize
                                .requestMatchers("/user")
                                .hasRole("USER")
                                .anyRequest()
                                .authenticated());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}
