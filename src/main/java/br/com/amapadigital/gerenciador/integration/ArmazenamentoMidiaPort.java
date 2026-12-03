package br.com.amapadigital.gerenciador.integration;
import java.io.InputStream;
/** Adaptador deve validar assinatura real, limitar leitura e impedir path traversal. */
public interface ArmazenamentoMidiaPort {
    enum Destino { NOTICIA, AUTOR, ARTICULISTA, IMPRESSO, PUBLICIDADE, PAUTA }
    record Midia(String referencia,String mimeType,long tamanho){}
    Midia salvar(InputStream conteudo,String nomeOriginal,String mimeType,long tamanho,Destino destino);
    Midia redimensionar(Midia origem,int largura);
    Midia copiarImagemPauta(String referencia);
}
