package cl.duoc.cdy2204.eventos_servicio.config;

import org.springframework.context.annotation.*;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration @EnableMethodSecurity
public class SeguridadConfig {
    @Bean
    SecurityFilterChain filtro(HttpSecurity http) throws Exception {
        http.csrf(csrf->csrf.disable());
        http.authorizeHttpRequests(reg->reg
        .requestMatchers("/actuator/**","/v3/api-docs/**","/swagger-ui/**").permitAll()
        .requestMatchers("/api/tickets/*/descargar").hasRole("SOLO_DESCARGA")
        .anyRequest().authenticated());
        http.oauth2ResourceServer(oauth->oauth.jwt(Customizer.withDefaults()));
        return http.build();
    }
}
