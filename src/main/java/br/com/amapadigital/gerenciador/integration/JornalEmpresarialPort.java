package br.com.amapadigital.gerenciador.integration;
import java.util.List;
public interface JornalEmpresarialPort {
    enum Status { RASCUNHO, PUBLICADO }
    record Pedido(List<Long> noticias,Long editoriaId,Status status,GuaraniPublicacaoPort.Modo modo,boolean recopiarFotos){
        public Pedido { noticias=List.copyOf(noticias);if(noticias.isEmpty() || noticias.stream().anyMatch(i->i<=0)) throw new IllegalArgumentException("Selecao invalida."); }
    }
    ResultadoIntegracao publicar(Pedido pedido);
}
