package br.com.amapadigital.gerenciador.integration;
import java.net.URI;
import java.time.Instant;
import java.util.List;
/** Credenciais e refresh token pertencem ao adaptador; nunca ao DTO HTTP. */
public interface GmailPort {
    record Mensagem(String id,String remetente,String assunto,String texto,String html,List<String> anexos){}
    record Conexao(boolean conectada,Instant expiraEm){}
    URI iniciarOAuth(String state);
    Conexao concluirOAuth(String code,String state);
    List<Mensagem> listar(int limite);
    Mensagem buscar(String id);
    void moverParaLixeira(String id);
}
