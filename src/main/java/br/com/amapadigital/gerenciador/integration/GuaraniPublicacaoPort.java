package br.com.amapadigital.gerenciador.integration;
import java.util.List;
public interface GuaraniPublicacaoPort {
    enum Modo { CADASTRAR, ATUALIZAR }
    enum Destino { LOCAL, ONLINE }
    record Pedido(List<Long> noticias,int tipo,int municipio,int jornalDigital,int destaque,
                  Modo modo,Destino destino,boolean recopiarFotos){
        public Pedido { noticias=List.copyOf(noticias);if(noticias.isEmpty() || noticias.stream().anyMatch(i->i<=0)) throw new IllegalArgumentException("Selecao invalida."); }
    }
    ResultadoIntegracao publicar(Pedido pedido);
}
