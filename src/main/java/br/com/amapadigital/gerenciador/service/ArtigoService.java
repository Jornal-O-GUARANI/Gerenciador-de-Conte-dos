package br.com.amapadigital.gerenciador.service;
import br.com.amapadigital.gerenciador.model.Artigo;
import br.com.amapadigital.gerenciador.dto.ArtigoRequest;
import br.com.amapadigital.gerenciador.repository.*;
import br.com.amapadigital.gerenciador.security.HtmlContent;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class ArtigoService {
    private final ArtigoRepository repository;
    private final ArticulistaRepository autores;
    public ArtigoService(ArtigoRepository repository, ArticulistaRepository autores) {
        this.repository = repository; this.autores = autores;
    }
    public List<Artigo> listar(Long idArticulista) { return idArticulista == null ? repository.findAll() : repository.findByIdArticulista(idArticulista); }
    public Artigo buscar(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro nao encontrado."));
    }
    @Transactional
    public Artigo salvar(Long id, ArtigoRequest d) {
        if (!autores.existsById(d.idArticulista())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Articulista inexistente.");
        Artigo n = id == null ? new Artigo() : buscar(id);
        n.setTituloArtigo(d.tituloArtigo());
        n.setIdArticulista(d.idArticulista());
        n.setTextoArtigo(HtmlContent.clean(d.textoArtigo()));
        n.setFotoArtigo(d.fotoArtigo());
        if (org.jsoup.Jsoup.parse(n.getTextoArtigo()).text().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Texto obrigatorio.");
        return repository.save(n);
    }
    @Transactional
    public void excluir(Long id) { repository.delete(buscar(id)); }
}
