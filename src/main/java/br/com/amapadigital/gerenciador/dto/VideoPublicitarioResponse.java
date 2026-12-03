package br.com.amapadigital.gerenciador.dto;
import br.com.amapadigital.gerenciador.model.VideoPublicitario;
import br.com.amapadigital.gerenciador.security.HtmlContent;
import java.time.LocalDate;
public record VideoPublicitarioResponse(Long id, LocalDate data, String titulo, String src, String link, String imagem, Integer disposicao, String video) {
    public static VideoPublicitarioResponse from(VideoPublicitario n) {
        return new VideoPublicitarioResponse(n.getId(), n.getData(), n.getTitulo(), n.getSrc(), n.getLink(), n.getImagem(), n.getDisposicao(), n.getVideo());
    }
}
