package br.com.amapadigital.gerenciador.dto;
import br.com.amapadigital.gerenciador.model.Impresso;
import br.com.amapadigital.gerenciador.security.HtmlContent;
import java.time.LocalDate;
public record ImpressoResponse(Long id, LocalDate data, String titulo, String texto, String imagem, String pdf, Integer tipo) {
    public static ImpressoResponse from(Impresso n) {
        return new ImpressoResponse(n.getId(), n.getData(), n.getTitulo(), HtmlContent.clean(n.getTexto()), n.getImagem(), n.getPdf(), n.getTipo());
    }
}
