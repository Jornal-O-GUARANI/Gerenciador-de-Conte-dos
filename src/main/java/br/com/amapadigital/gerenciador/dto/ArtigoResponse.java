package br.com.amapadigital.gerenciador.dto;
import br.com.amapadigital.gerenciador.model.Artigo;
import br.com.amapadigital.gerenciador.security.HtmlContent;
public record ArtigoResponse(Long idArtigo, String tituloArtigo, Long idArticulista, String textoArtigo, String fotoArtigo) {
    public static ArtigoResponse from(Artigo n) {
        return new ArtigoResponse(n.getIdArtigo(), n.getTituloArtigo(), n.getIdArticulista(), HtmlContent.clean(n.getTextoArtigo()), n.getFotoArtigo());
    }
}
