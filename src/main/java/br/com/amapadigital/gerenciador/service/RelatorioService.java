package br.com.amapadigital.gerenciador.service;
import br.com.amapadigital.gerenciador.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;
import java.util.*;
@Service
public class RelatorioService {
    private final RelatorioRepository repository;
    private final ArtigoRepository artigos;
    private final EditoriaRepository editorias;
    public RelatorioService(RelatorioRepository repository,ArtigoRepository artigos,EditoriaRepository editorias){this.repository=repository;this.artigos=artigos;this.editorias=editorias;}
    public record Contagem(Integer editoriaId,String editoria,long total){}
    public record Relatorio(LocalDateTime inicio,LocalDateTime fim,long noticias,long noticiasComFoto,long artigosTotalGeral,List<Contagem> porEditoria){}
    @Transactional(readOnly=true)
    public Relatorio gerar(LocalDateTime inicio,LocalDateTime fim){
        if(inicio==null || fim==null || fim.isBefore(inicio)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Periodo invalido.");
        var resumo=repository.resumo(inicio,fim);Map<Integer,String> nomes=new HashMap<>();
        editorias.findAll().forEach(e->nomes.put(e.getId(),e.getNome()));
        var porTipo=repository.porEditoria(inicio,fim).stream().map(p->new Contagem(p.getTipo(),nomes.getOrDefault(p.getTipo(),"Editoria " + p.getTipo()),p.getTotal())).toList();
        return new Relatorio(inicio,fim,resumo.getTotal(),resumo.getComFoto(),artigos.count(),porTipo);
    }
}
