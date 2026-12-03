package br.com.amapadigital.gerenciador.service;

import br.com.amapadigital.gerenciador.model.Usuario;
import br.com.amapadigital.gerenciador.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

@Service
public class AuthService {
    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;
    private final String dummyHash;
    public AuthService(UsuarioRepository repository, PasswordEncoder encoder) {
        this.repository = repository; this.encoder = encoder;
        this.dummyHash = encoder.encode("dummy-password-used-for-timing-only");
    }
    @Transactional(readOnly=true)
    public Optional<Usuario> autenticar(String login, String password) {
        if (login == null || password == null || login.isBlank() || password.isEmpty()) return Optional.empty();
        var found = repository.findByLogin(login);
        String hash = found.map(Usuario::getSenha).orElse("");
        boolean bcrypt = hash.matches("\\$2[aby]\\$.*");
        boolean tooLong = password.getBytes(StandardCharsets.UTF_8).length > 72;
        boolean valid = encoder.matches(tooLong ? "dummy" : password, bcrypt && !tooLong ? hash : dummyHash);
        return valid && bcrypt && !tooLong ? found : Optional.empty();
    }
}
