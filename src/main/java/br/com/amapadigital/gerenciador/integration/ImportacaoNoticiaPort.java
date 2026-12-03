package br.com.amapadigital.gerenciador.integration;
import java.net.URI;
import java.util.List;
/** Adaptador HTTP/parser ainda nao conectado. Deve aplicar allowlist de hosts e limites contra SSRF. */
public interface ImportacaoNoticiaPort {
    record NoticiaImportada(URI origem,String titulo,String subtitulo,String textoHtml,List<URI> imagens){}
    NoticiaImportada extrair(URI origem);
    List<URI> listarFonte(URI fonte,int limite);
}
