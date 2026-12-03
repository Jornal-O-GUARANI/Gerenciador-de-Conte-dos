package br.com.amapadigital.gerenciador.service;
import br.com.amapadigital.gerenciador.model.ComandoIA;
import br.com.amapadigital.gerenciador.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service
@Transactional(readOnly=true)
public class ComandoIAService {
    private final ComandoIARepository repository;
    private final UsuarioRepository usuarios;
    public ComandoIAService(ComandoIARepository repository,UsuarioRepository usuarios){this.repository=repository;this.usuarios=usuarios;}
    private Long usuario(String login){return usuarios.findByLogin(login).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Conta inexistente.")).getIdUsuario();}
    public List<ComandoIA> listar(String login){return repository.findByIdUsuarioOrderByOrdemAscIdAsc(usuario(login));}
    @Transactional public ComandoIA salvar(String login,String texto){
        Long id=usuario(login);ComandoIA c=new ComandoIA();c.setIdUsuario(id);c.setComando(texto.trim());c.setOrdem(repository.ultimaOrdem(id)+1);return repository.save(c);
    }
    @Transactional public void excluir(String login,Long id){repository.delete(repository.findByIdAndIdUsuario(id,usuario(login))
        .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Comando nao encontrado.")));}
    public List<String> padroes(){return List.of("Corrija a capitalizacao do titulo.","Crie um chapeu jornalistico.","Gere um subtitulo jornalistico.","Resuma o primeiro paragrafo.","Corrija ortografia, gramatica e concordancia preservando o sentido.");}
}
