package br.com.amapadigital.gerenciador.model;
/** Somente acoes editoriais permitidas; nunca comandos de shell ou campos de autenticacao. */
public sealed interface AcaoEditor permits AcaoEditor.PreencherCampo,AcaoEditor.RemoverTrecho {
    enum Campo { TITULO, SUBTITULO, CHAPEU, TEXTO }
    record PreencherCampo(Campo campo,String valor) implements AcaoEditor {}
    record RemoverTrecho(String trecho) implements AcaoEditor {}
}
