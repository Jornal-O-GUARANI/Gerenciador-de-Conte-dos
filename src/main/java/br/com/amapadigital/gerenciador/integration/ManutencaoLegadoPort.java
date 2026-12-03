package br.com.amapadigital.gerenciador.integration;
/** Operacoes administrativas sempre explicitas; nao executadas na inicializacao. */
public interface ManutencaoLegadoPort {
    ResultadoIntegracao repararSlugs(boolean simular);
    ResultadoIntegracao repararImagensPautas(boolean simular);
    ResultadoIntegracao diagnosticarEsquema();
}
