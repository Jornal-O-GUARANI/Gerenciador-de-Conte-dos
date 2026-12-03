package br.com.amapadigital.gerenciador.integration;
import java.time.LocalDateTime;
import java.util.List;
/** Representa envio/recebimento de noticias, imagens e tags; sem chamada remota automatica. */
public interface SincronizacaoNoticiasPort {
    ResultadoIntegracao enviar(LocalDateTime inicio,LocalDateTime fim,List<Long> noticias);
    ResultadoIntegracao receber(List<ImportacaoNoticiaPort.NoticiaImportada> noticias);
}
