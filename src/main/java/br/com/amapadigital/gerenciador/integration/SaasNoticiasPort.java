package br.com.amapadigital.gerenciador.integration;
import java.util.List;
/** Equivalente a saas_noticias.php e migrar_noticias_saas.php; sem cliente remoto nesta etapa. */
public interface SaasNoticiasPort {
    List<ImportacaoNoticiaPort.NoticiaImportada> consultar(int limite);
}
