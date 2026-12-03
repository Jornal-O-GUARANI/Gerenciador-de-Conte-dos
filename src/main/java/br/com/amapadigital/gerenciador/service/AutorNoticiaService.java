package br.com.amapadigital.gerenciador.service;
import br.com.amapadigital.gerenciador.model.AutorNoticia;
import br.com.amapadigital.gerenciador.dto.AutorNoticiaRequest;
import br.com.amapadigital.gerenciador.repository.AutorNoticiaRepository;
import br.com.amapadigital.gerenciador.security.HtmlContent;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly=true)
public class AutorNoticiaService {
    private final AutorNoticiaRepository repository;
    public AutorNoticiaService(AutorNoticiaRepository repository) { this.repository=repository; }
    public Page<AutorNoticia> listar(Pageable page) { return repository.findAll(page); }
    public AutorNoticia buscar(Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Registro nao encontrado.")); }
    @Transactional
    public AutorNoticia salvar(Long id,AutorNoticiaRequest d) {
        AutorNoticia n=id==null ? new AutorNoticia() : buscar(id);
        String slug=d.slug()==null ? SlugService.normalizar(d.nome(),180) : d.slug();
        if(slug.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Informe um slug valido para o autor.");
        if(repository.existsBySlugAndIdNot(slug,id==null ? -1L : id)) throw new ResponseStatusException(HttpStatus.CONFLICT,"Slug de autor ja utilizado.");
        n.setNome(d.nome());
        n.setSlug(slug);
        n.setDescricao(HtmlContent.clean(d.descricao()));
        n.setFoto(d.foto());
        n.setFacebook(d.facebook());
        n.setTwitter(d.twitter());
        n.setInstagram(d.instagram());
        n.setLinkedin(d.linkedin());
        n.setSite(d.site());
        n.setAtivo(d.ativo());
        return repository.save(n);
    }
    @Transactional
    public void excluir(Long id) { repository.delete(buscar(id)); }
}
