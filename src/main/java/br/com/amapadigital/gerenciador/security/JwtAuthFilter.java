package br.com.amapadigital.gerenciador.security;

import br.com.amapadigital.gerenciador.repository.UsuarioRepository;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtService jwt;
    private final AccessPolicy policy;
    private final UsuarioRepository users;
    public JwtAuthFilter(JwtService jwt, AccessPolicy policy, UsuarioRepository users) {
        this.jwt = jwt; this.policy = policy; this.users = users;
    }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String header = request.getHeader("Authorization");
        if (header != null) {
            try {
                if (!header.startsWith("Bearer ")) throw new IllegalArgumentException();
                String login = jwt.extrairClaims(header.substring(7)).getSubject();
                // Reconsulta a conta e as permissoes atuais: contas removidas nao mantem acesso.
                var user = users.findByLogin(login);
                if (user.isEmpty()) throw new IllegalArgumentException();
                SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(
                        login, null, List.of(new SimpleGrantedAuthority("ROLE_" + policy.role(user.get().getLogin())))));
            } catch (JwtException | IllegalArgumentException ex) {
                SecurityContextHolder.clearContext();
                response.setStatus(401); response.setContentType("application/problem+json;charset=UTF-8");
                response.getWriter().write("{\"status\":401,\"detail\":\"Sessao invalida ou expirada. Entre novamente.\"}");
                return;
            }
        }
        chain.doFilter(request, response);
    }
}
