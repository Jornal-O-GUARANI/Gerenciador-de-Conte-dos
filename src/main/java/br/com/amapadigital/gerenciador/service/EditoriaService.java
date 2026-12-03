package br.com.amapadigital.gerenciador.service;
import br.com.amapadigital.gerenciador.model.Editoria;
import br.com.amapadigital.gerenciador.dto.EditoriaRequest;
import br.com.amapadigital.gerenciador.repository.EditoriaRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@Service
@Transactional(readOnly=true)
public class EditoriaService {
    private final EditoriaRepository repository;
    public EditoriaService(EditoriaRepository repository){this.repository=repository;}
    public Page<Editoria> listar(boolean incluirInativas,Pageable page){return incluirInativas ? repository.findAll(page) : repository.findByAtivaTrue(page);}
    public Editoria buscar(Integer id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Editoria nao encontrada."));}
    @Transactional public Editoria salvar(Integer id,EditoriaRequest dados){
        Editoria e=id==null ? new Editoria() : buscar(id);
        String nome=dados.nome().trim();String slug=dados.slug()==null ? SlugService.normalizar(nome,120) : dados.slug();
        if(slug.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Informe um slug valido.");
        int outro=id==null ? -1 : id;
        if(repository.existsBySlugAndIdNot(slug,outro) || repository.existsByNomeIgnoreCaseAndIdNot(nome,outro))
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Nome ou slug de editoria ja utilizado.");
        e.setNome(nome);e.setSlug(slug);e.setDescricao(dados.descricao());if(dados.ativa()!=null) e.setAtiva(dados.ativa());return repository.save(e);
    }
    @Transactional public void desativar(Integer id){Editoria e=buscar(id);e.setAtiva(false);repository.save(e);}
}
