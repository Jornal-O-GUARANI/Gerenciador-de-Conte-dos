package br.com.amapadigital.gerenciador.service;
import br.com.amapadigital.gerenciador.model.Articulista;
import br.com.amapadigital.gerenciador.dto.ArticulistaRequest;
import br.com.amapadigital.gerenciador.repository.*;
import br.com.amapadigital.gerenciador.security.HtmlContent;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class ArticulistaService {
    private final ArticulistaRepository repository;
    public ArticulistaService(ArticulistaRepository repository) {
        this.repository = repository;
    }
    public List<Articulista> listar() { return repository.findAll(); }
    public Articulista buscar(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro nao encontrado."));
    }
    @Transactional
    public Articulista salvar(Long id, ArticulistaRequest d) {
        Articulista n = id == null ? new Articulista() : buscar(id);
        n.setNomeArticulista(d.nomeArticulista());
        n.setPaginaArticulista(d.paginaArticulista());
        n.setDadosArticulista(HtmlContent.clean(d.dadosArticulista()));
        n.setFotoArticulista(d.fotoArticulista());
        n.setFacebook(d.facebook());
        n.setTwitter(d.twitter());
        n.setGoogle(d.google());
        n.setInstagram(d.instagram());
        if (n.getPaginaArticulista() == null || n.getPaginaArticulista().isBlank()) {
            String slug = java.text.Normalizer.normalize(n.getNomeArticulista(), java.text.Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "").toLowerCase(java.util.Locale.ROOT).replaceAll("[^a-z0-9]+", "_").replaceAll("^_|_$", "");
            if (slug.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe uma pagina valida.");
            n.setPaginaArticulista(slug);
        }
        return repository.save(n);
    }
    @Transactional
    public void excluir(Long id) { repository.delete(buscar(id)); }
}
