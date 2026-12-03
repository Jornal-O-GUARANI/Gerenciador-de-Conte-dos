package br.com.amapadigital.gerenciador.service;
import br.com.amapadigital.gerenciador.model.Impresso;
import br.com.amapadigital.gerenciador.dto.ImpressoRequest;
import br.com.amapadigital.gerenciador.repository.ImpressoRepository;
import br.com.amapadigital.gerenciador.security.HtmlContent;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly=true)
public class ImpressoService {
    private final ImpressoRepository repository;
    public ImpressoService(ImpressoRepository repository) { this.repository=repository; }
    public Page<Impresso> listar(Pageable page) { return repository.findAll(page); }
    public Impresso buscar(Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Registro nao encontrado.")); }
    @Transactional
    public Impresso salvar(Long id,ImpressoRequest d) {
        Impresso n=id==null ? new Impresso() : buscar(id);
        if(!d.pdf().toLowerCase(java.util.Locale.ROOT).endsWith(".pdf")) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Referencia de PDF invalida.");
        n.setData(d.data());
        n.setTitulo(d.titulo());
        n.setTexto(HtmlContent.clean(d.texto()));
        n.setImagem(d.imagem());
        n.setPdf(d.pdf());
        n.setTipo(d.tipo());
        return repository.save(n);
    }
    @Transactional
    public void excluir(Long id) { repository.delete(buscar(id)); }
}
