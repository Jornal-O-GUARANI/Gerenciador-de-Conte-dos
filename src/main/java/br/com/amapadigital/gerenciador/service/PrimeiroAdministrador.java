package br.com.amapadigital.gerenciador.service;

import br.com.amapadigital.gerenciador.model.Usuario;
import br.com.amapadigital.gerenciador.repository.UsuarioRepository;
import br.com.amapadigital.gerenciador.security.AccessPolicy;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.nio.charset.StandardCharsets;

/** Cadastro solicitado pelo operador, sem conta ou senha predefinida. */
@Component
@ConditionalOnProperty(name="app.create-admin", havingValue="true")
public class PrimeiroAdministrador implements ApplicationRunner {
    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final AccessPolicy policy;
    private final Environment env;
    public PrimeiroAdministrador(UsuarioRepository usuarios, PasswordEncoder encoder, AccessPolicy policy, Environment env) {
        this.usuarios=usuarios; this.encoder=encoder; this.policy=policy; this.env=env;
    }
    @Override @Transactional
    public void run(ApplicationArguments args) {
        if (usuarios.count()!=0) throw new IllegalStateException("A primeira conta ja foi cadastrada. Inicie sem --app.create-admin=true.");
        String nome=env.getProperty("INITIAL_ADMIN_NAME", "").trim();
        String login=env.getProperty("INITIAL_ADMIN_LOGIN", "").trim();
        String senha=env.getProperty("INITIAL_ADMIN_PASSWORD", "");
        if (nome.isEmpty() || nome.length()>255 || login.isEmpty() || login.length()>100
                || senha.isBlank() || senha.length()<12 || senha.getBytes(StandardCharsets.UTF_8).length>72)
            throw new IllegalArgumentException("Preencha nome, login e senha da primeira conta (12 caracteres a 72 bytes).");
        if (!"ADMIN".equals(policy.role(login))) throw new IllegalArgumentException("Inclua o login da primeira conta em ADMIN_LOGINS.");
        Usuario usuario=new Usuario(); usuario.setNome(nome); usuario.setLogin(login); usuario.setSenha(encoder.encode(senha));
        usuarios.save(usuario);
    }
}
