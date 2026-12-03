package br.com.amapadigital.gerenciador.dto;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSetter;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/** Campo ausente preserva o valor; null explicito limpa campos opcionais. */
public class NoticiaRequest {
    @JsonIgnore
    private final Set<String> presentes = new HashSet<>();
    public boolean contem(String campo) { return presentes.contains(campo); }
    @Size(max=150)
    private String chapeu;
    public String getChapeu() { return chapeu; }
    @JsonSetter("chapeu")
    public void setChapeu(String valor) { presentes.add("chapeu"); this.chapeu = valor; }
    @Size(max=500)
    private String titulo;
    public String getTitulo() { return titulo; }
    @JsonSetter("titulo")
    public void setTitulo(String valor) { presentes.add("titulo"); this.titulo = valor; }
    @Size(max=100000)
    private String subtitulo;
    public String getSubtitulo() { return subtitulo; }
    @JsonSetter("subtitulo")
    public void setSubtitulo(String valor) { presentes.add("subtitulo"); this.subtitulo = valor; }
    @Size(max=1000000)
    private String texto;
    public String getTexto() { return texto; }
    @JsonSetter("texto")
    public void setTexto(String valor) { presentes.add("texto"); this.texto = valor; }
    @Size(max=250)
    private String imagemPrincipal;
    public String getImagemPrincipal() { return imagemPrincipal; }
    @JsonSetter("imagemPrincipal")
    public void setImagemPrincipal(String valor) { presentes.add("imagemPrincipal"); this.imagemPrincipal = valor; }
    @Size(max=255)
    @Pattern(regexp="[a-z0-9]+(?:-[a-z0-9]+)*")
    private String slug;
    public String getSlug() { return slug; }
    @JsonSetter("slug")
    public void setSlug(String valor) { presentes.add("slug"); this.slug = valor; }
    @Size(max=255)
    private String metaTitle;
    public String getMetaTitle() { return metaTitle; }
    @JsonSetter("metaTitle")
    public void setMetaTitle(String valor) { presentes.add("metaTitle"); this.metaTitle = valor; }
    @Size(max=10000)
    private String metaDescription;
    public String getMetaDescription() { return metaDescription; }
    @JsonSetter("metaDescription")
    public void setMetaDescription(String valor) { presentes.add("metaDescription"); this.metaDescription = valor; }
    @Size(max=10000)
    private String keywords;
    public String getKeywords() { return keywords; }
    @JsonSetter("keywords")
    public void setKeywords(String valor) { presentes.add("keywords"); this.keywords = valor; }
    
    private LocalDateTime data;
    public LocalDateTime getData() { return data; }
    @JsonSetter("data")
    public void setData(LocalDateTime valor) { presentes.add("data"); this.data = valor; }
    @Min(0)
    private Integer tipo;
    public Integer getTipo() { return tipo; }
    @JsonSetter("tipo")
    public void setTipo(Integer valor) { presentes.add("tipo"); this.tipo = valor; }
    @Min(0) @Max(2)
    private Integer destaque;
    public Integer getDestaque() { return destaque; }
    @JsonSetter("destaque")
    public void setDestaque(Integer valor) { presentes.add("destaque"); this.destaque = valor; }
    @Size(max=50)
    private String fonteNoticia;
    public String getFonteNoticia() { return fonteNoticia; }
    @JsonSetter("fonteNoticia")
    public void setFonteNoticia(String valor) { presentes.add("fonteNoticia"); this.fonteNoticia = valor; }
    @Positive
    private Long idAutorNoticia;
    public Long getIdAutorNoticia() { return idAutorNoticia; }
    @JsonSetter("idAutorNoticia")
    public void setIdAutorNoticia(Long valor) { presentes.add("idAutorNoticia"); this.idAutorNoticia = valor; }
}
