package br.com.amapadigital.gerenciador.dto;
import br.com.amapadigital.gerenciador.model.Articulista;
import br.com.amapadigital.gerenciador.security.HtmlContent;
public record ArticulistaResponse(Long idArticulista, String nomeArticulista, String paginaArticulista, String dadosArticulista, String fotoArticulista, String facebook, String twitter, String google, String instagram) {
    public static ArticulistaResponse from(Articulista n) {
        return new ArticulistaResponse(n.getIdArticulista(), n.getNomeArticulista(), n.getPaginaArticulista(), HtmlContent.clean(n.getDadosArticulista()), n.getFotoArticulista(), n.getFacebook(), n.getTwitter(), n.getGoogle(), n.getInstagram());
    }
}
