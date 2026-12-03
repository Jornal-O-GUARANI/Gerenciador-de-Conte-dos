package br.com.amapadigital.gerenciador.model;
import java.util.Locale;
public enum StatusPauta {
    PENDENTE, PROCESSADA, PUBLICADA, CADASTRADA, DESCARTADA, IRRELEVANTE, ERRO;
    public String codigo(){return name().toLowerCase(Locale.ROOT);}
    public static StatusPauta from(String value){return valueOf(value.toUpperCase(Locale.ROOT));}
    public boolean finalizada(){return this==PUBLICADA || this==CADASTRADA || this==DESCARTADA;}
}
