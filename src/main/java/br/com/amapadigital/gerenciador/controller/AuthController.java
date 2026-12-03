package br.com.amapadigital.gerenciador.controller;

import br.com.amapadigital.gerenciador.security.*;
import br.com.amapadigital.gerenciador.service.AuthService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService auth;
    private final JwtService jwt;
    private final AccessPolicy policy;
    public AuthController(AuthService auth, JwtService jwt, AccessPolicy policy) {
        this.auth = auth; this.jwt = jwt; this.policy = policy;
    }
    public record LoginRequest(@NotBlank @Size(max=100) String login, @NotBlank @Size(max=256) String senha) {}
    public record UsuarioResponse(Long idUsuario, String nome, String login, String role) {}
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        var user = auth.autenticar(request.login(), request.senha()).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Login ou senha invalidos."));
        String role = policy.role(user.getLogin());
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(Map.of(
                "token", jwt.gerarToken(user.getLogin(), role), "usuario",
                new UsuarioResponse(user.getIdUsuario(), user.getNome(), user.getLogin(), role)));
    }
    @GetMapping("/me")
    public Map<String, String> me(Principal principal) {
        return Map.of("login", principal.getName(), "role", policy.role(principal.getName()));
    }
}
