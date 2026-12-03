package br.com.amapadigital.gerenciador.service;
import br.com.amapadigital.gerenciador.model.Noticia;
import br.com.amapadigital.gerenciador.dto.NoticiaResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import java.util.function.*;

@Service
public class GaleriaNoticiaService {
    private final NoticiaService noticias;
    public GaleriaNoticiaService(NoticiaService noticias){this.noticias=noticias;}
    public record Imagem(int posicao,String arquivo,String legenda) {}
    @Transactional(readOnly=true)
    public List<Imagem> listar(Long id){
        Noticia n=noticias.buscarPorId(id);var c=n.getComplemento();
        List<Imagem> result=new ArrayList<>();result.add(new Imagem(1,n.getImagemPrincipal(),c.getLegenda1()));
        result.add(new Imagem(2,c.getImagem2(),c.getLegenda1()));
        result.add(new Imagem(3,c.getImagem3(),c.getLegenda2()));
        result.add(new Imagem(4,c.getImagem4(),c.getLegenda3()));
        result.add(new Imagem(5,c.getImagem5(),c.getLegenda4()));
        result.add(new Imagem(6,c.getImagem6(),c.getLegenda5()));
        result.add(new Imagem(7,c.getImagem7(),c.getLegenda6()));
        result.add(new Imagem(8,c.getImagem8(),c.getLegenda7()));
        result.add(new Imagem(9,c.getImagem9(),c.getLegenda8()));
        result.add(new Imagem(10,c.getImagem10(),c.getLegenda9()));
        result.add(new Imagem(11,c.getImagem11(),c.getLegenda10()));
        return List.copyOf(result);
    }
    @Transactional
    public NoticiaResponse promover(Long id,int posicao){
        if(posicao<2 || posicao>11) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Posicao deve estar entre 2 e 11.");
        Noticia n=noticias.buscarPorId(id);var c=n.getComplemento();
        List<Supplier<String>> fotos=List.of(c::getImagem2, c::getImagem3, c::getImagem4, c::getImagem5, c::getImagem6, c::getImagem7, c::getImagem8, c::getImagem9, c::getImagem10, c::getImagem11);
        List<Consumer<String>> definir=List.of(c::setImagem2, c::setImagem3, c::setImagem4, c::setImagem5, c::setImagem6, c::setImagem7, c::setImagem8, c::setImagem9, c::setImagem10, c::setImagem11);
        String foto=fotos.get(posicao-2).get();
        if(foto==null || foto.isBlank()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Imagem interna vazia.");
        definir.get(posicao-2).accept(n.getImagemPrincipal()==null ? "" : n.getImagemPrincipal());n.setImagemPrincipal(foto);
        if(posicao>2){
            List<Supplier<String>> legendas=List.of(c::getLegenda2, c::getLegenda3, c::getLegenda4, c::getLegenda5, c::getLegenda6, c::getLegenda7, c::getLegenda8, c::getLegenda9, c::getLegenda10);
            List<Consumer<String>> definirLegenda=List.of(c::setLegenda2, c::setLegenda3, c::setLegenda4, c::setLegenda5, c::setLegenda6, c::setLegenda7, c::setLegenda8, c::setLegenda9, c::setLegenda10);
            String legenda=legendas.get(posicao-3).get();definirLegenda.get(posicao-3).accept(c.getLegenda1());c.setLegenda1(legenda);
        }
        // Entidade gerenciada e persistida ao concluir a transacao.
        return NoticiaResponse.from(n);
    }
}
