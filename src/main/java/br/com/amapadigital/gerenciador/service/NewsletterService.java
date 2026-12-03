package br.com.amapadigital.gerenciador.service;
import br.com.amapadigital.gerenciador.model.NewsletterInscrito;
import br.com.amapadigital.gerenciador.repository.NewsletterRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.io.*;
import java.nio.charset.StandardCharsets;

@Service
@Transactional(readOnly=true)
public class NewsletterService {
    private final NewsletterRepository repository;
    public NewsletterService(NewsletterRepository repository){this.repository=repository;}
    public Page<NewsletterInscrito> listar(Pageable page){return repository.findAll(page);}
    @Transactional public void excluir(Long id){repository.delete(repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Inscricao nao encontrada.")));}
    /** Streaming em paginas, com o mesmo limite de 50 mil linhas do PHP. */
    public void exportar(OutputStream output) throws IOException {
        Writer writer=new OutputStreamWriter(output,StandardCharsets.UTF_8);
        writer.write("\uFEFFID,Email,Origem,IP,Data cadastro\r\n");
        for(int numero=0;numero<50;numero++){
            Page<NewsletterInscrito> page=repository.findAll(PageRequest.of(numero,1000,Sort.by(Sort.Direction.DESC,"id")));
            for(NewsletterInscrito n:page){writer.write(csv(n.getId())+","+csv(n.getEmail())+","+csv(n.getOrigem())+","+csv(n.getIp())+","+csv(n.getDataCadastro())+"\r\n");}
            writer.flush();if(!page.hasNext()) break;
        }
    }
    static String csv(Object value){
        String text=value==null ? "" : value.toString();
        // Evita formulas em planilhas, inclusive depois de espacos ou caracteres de controle.
        if(text.stripLeading().matches("(?s)^[=+@-].*") || text.startsWith("\t") || text.startsWith("\r") || text.startsWith("\n")) text="'"+text;
        return "\""+text.replace("\"","\"\"")+"\"";
    }
}
