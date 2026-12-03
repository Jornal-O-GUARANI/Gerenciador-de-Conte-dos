package br.com.amapadigital.gerenciador.integration;
/** Limpeza local e transporte de loterias.json; adaptador de arquivos/rede pendente. */
public interface CachePremiumPort {
    int limparPaginasETemporarios();
    ResultadoIntegracao enviarLoterias();
    void receberLoterias(String json);
}
