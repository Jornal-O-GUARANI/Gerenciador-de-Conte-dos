package br.com.amapadigital.gerenciador.dto;
import br.com.amapadigital.gerenciador.model.AutorNoticia;
import br.com.amapadigital.gerenciador.security.HtmlContent;
import java.time.LocalDate;
public record AutorNoticiaResponse(Long id, String nome, String slug, String descricao, String foto, String facebook, String twitter, String instagram, String linkedin, String site, Boolean ativo) {
    public static AutorNoticiaResponse from(AutorNoticia n) {
        return new AutorNoticiaResponse(n.getId(), n.getNome(), n.getSlug(), HtmlContent.clean(n.getDescricao()), n.getFoto(), n.getFacebook(), n.getTwitter(), n.getInstagram(), n.getLinkedin(), n.getSite(), n.getAtivo());
    }
}
