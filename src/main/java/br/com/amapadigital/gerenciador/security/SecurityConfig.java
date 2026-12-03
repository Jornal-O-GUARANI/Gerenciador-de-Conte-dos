package br.com.amapadigital.gerenciador.security;

import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
    private final JwtAuthFilter filter;
    public SecurityConfig(JwtAuthFilter filter) { this.filter = filter; }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable())
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .requestCache(cache -> cache.disable())
            .headers(headers -> headers.contentSecurityPolicy(csp -> csp.policyDirectives(
                "default-src 'self'; script-src 'self'; style-src 'self'; img-src 'self' https: http:; object-src 'none'; base-uri 'none'; frame-ancestors 'none'; form-action 'self'")))
            .exceptionHandling(errors -> errors
                .authenticationEntryPoint((req, res, ex) -> {
                    res.setStatus(401); res.setContentType("application/problem+json;charset=UTF-8");
                    res.getWriter().write("{\"status\":401,\"detail\":\"Autenticacao necessaria.\"}");
                })
                .accessDeniedHandler((req, res, ex) -> {
                    res.setStatus(403); res.setContentType("application/problem+json;charset=UTF-8");
                    res.getWriter().write("{\"status\":403,\"detail\":\"Voce nao tem permissao para esta operacao.\"}");
                }))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET, "/", "/index.html", "/admin.html", "/assets/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/noticias", "/api/noticias/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/auth/me").authenticated()
                .requestMatchers(HttpMethod.GET,"/api/editorias","/api/editorias/**").hasAnyRole("ADMIN","EDITOR")
                .requestMatchers("/api/editorias","/api/editorias/**","/api/newsletter","/api/newsletter/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE,"/api/ia/comandos/**").hasAnyRole("ADMIN","EDITOR")
                .requestMatchers(HttpMethod.DELETE, "/api/**").hasRole("ADMIN")
                .requestMatchers("/api/noticias/**", "/api/noticias", "/api/artigos/**", "/api/artigos",
                        "/api/articulistas/**", "/api/articulistas", "/api/ia/pautas/**", "/api/ia/pautas",
                        "/api/autores-noticia","/api/autores-noticia/**","/api/impressos","/api/impressos/**",
                        "/api/videos-publicitarios","/api/videos-publicitarios/**","/api/relatorios/**",
                        "/api/ia/comandos","/api/ia/comandos/**","/api/funcionalidades").hasAnyRole("ADMIN", "EDITOR")
                .anyRequest().denyAll())
            .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class).build();
    }
}
