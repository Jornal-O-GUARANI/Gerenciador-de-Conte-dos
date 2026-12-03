package br.com.amapadigital.gerenciador.service;
import java.text.Normalizer;
import java.util.Locale;
public final class SlugService {
    private SlugService() {}
    public static String normalizar(String texto,int limite) {
        String valor=Normalizer.normalize(texto,Normalizer.Form.NFD).replaceAll("\\p{M}+", "")
            .toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+","-").replaceAll("^-|-$", "");
        return valor.substring(0,Math.min(limite,valor.length())).replaceAll("-$", "");
    }
}
