package br.com.amapadigital.gerenciador.service;
import br.com.amapadigital.gerenciador.model.VideoPublicitario;
import br.com.amapadigital.gerenciador.dto.VideoPublicitarioRequest;
import br.com.amapadigital.gerenciador.repository.VideoPublicitarioRepository;
import br.com.amapadigital.gerenciador.security.HtmlContent;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly=true)
public class VideoPublicitarioService {
    private final VideoPublicitarioRepository repository;
    public VideoPublicitarioService(VideoPublicitarioRepository repository) { this.repository=repository; }
    public Page<VideoPublicitario> listar(Pageable page) { return repository.findAll(page); }
    public VideoPublicitario buscar(Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Registro nao encontrado.")); }
    @Transactional
    public VideoPublicitario salvar(Long id,VideoPublicitarioRequest d) {
        VideoPublicitario n=id==null ? new VideoPublicitario() : buscar(id);
        n.setData(d.data());
        n.setTitulo(d.titulo());
        n.setSrc(d.src());
        n.setLink(d.link());
        n.setImagem(d.imagem());
        n.setDisposicao(d.disposicao());
        n.setVideo(d.video());
        return repository.save(n);
    }
    @Transactional
    public void excluir(Long id) { repository.delete(buscar(id)); }
}
