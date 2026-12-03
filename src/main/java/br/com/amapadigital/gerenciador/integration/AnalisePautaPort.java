package br.com.amapadigital.gerenciador.integration;
public interface AnalisePautaPort {
    record Email(String remetente,String assunto,String corpoOriginal){}
    ResultadoAnalisePauta analisar(Email email);
}
