package br.com.amapadigital.gerenciador.security;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.safety.Safelist;

/** HTML editorial permitido. Tambem usado na leitura para proteger dados legados. */
public final class HtmlContent {
    private HtmlContent() {}

    public static String clean(String value) {
        if (value == null) return null;
        return Jsoup.clean(value, "", Safelist.basic()
                .addTags("h2", "h3", "h4")
                .addEnforcedAttribute("a", "rel", "nofollow noopener noreferrer"),
                new Document.OutputSettings().prettyPrint(false));
    }
}
