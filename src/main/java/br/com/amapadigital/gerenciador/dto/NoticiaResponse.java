package br.com.amapadigital.gerenciador.dto;
import br.com.amapadigital.gerenciador.model.Noticia;
import br.com.amapadigital.gerenciador.security.HtmlContent;
import java.time.LocalDateTime;

public record NoticiaResponse(Long id, String chapeu, String titulo, String subtitulo, String texto, String imagemPrincipal, String slug, String metaTitle, String metaDescription, String keywords, LocalDateTime data, Integer tipo, Integer destaque, String fonteNoticia, Long idAutorNoticia) {
    public static NoticiaResponse from(Noticia n) {
        return new NoticiaResponse(n.getId(), n.getChapeu(), n.getTitulo(), n.getSubtitulo(), HtmlContent.clean(n.getTexto()), n.getImagemPrincipal(), n.getSlug(), n.getMetaTitle(), n.getMetaDescription(), n.getKeywords(), n.getData(), n.getTipo(), n.getDestaque(), n.getFonteNoticia(), n.getIdAutorNoticia());
    }
}
