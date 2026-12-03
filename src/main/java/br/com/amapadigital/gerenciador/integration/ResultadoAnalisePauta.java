package br.com.amapadigital.gerenciador.integration;
/** Saida estruturada esperada dos provedores usados no PHP (Ollama ou API). */
public record ResultadoAnalisePauta(String titulo,String subtitulo,String textoHtml,String chapeu,
    int tipoNoticia,int destaque,String fonte,String creditoImagem,int relevanciaScore,
    String relevanciaMotivo,String resumo,String metaTitle,String metaDescription,String keywords,
    boolean relevante,boolean publicarAutomatico) {
    public ResultadoAnalisePauta {
        if(relevanciaScore<0 || relevanciaScore>100 || destaque<0 || destaque>2 || tipoNoticia<=0)
            throw new IllegalArgumentException("Resultado de analise invalido.");
    }
}
