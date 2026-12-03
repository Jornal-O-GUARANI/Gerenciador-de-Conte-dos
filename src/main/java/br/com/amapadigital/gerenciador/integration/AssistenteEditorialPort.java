package br.com.amapadigital.gerenciador.integration;
import java.util.List;
import br.com.amapadigital.gerenciador.model.AcaoEditor;
public interface AssistenteEditorialPort {
    record Contexto(String titulo,String subtitulo,String chapeu,String texto){}
    record Mensagem(String papel,String texto){}
    record Resposta(String texto,List<AcaoEditor> acoes){}
    String reescrever(String texto,String instrucao);
    Contexto otimizar(Contexto contexto);
    Resposta conversar(Contexto contexto,List<Mensagem> historico);
}
