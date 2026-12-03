package br.com.amapadigital.gerenciador.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "noticia")
public class Noticia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_noticia")
    private Long id;

    @Column(name = "chapeu_noticia", length = 150)
    private String chapeu;

    @Column(name = "titulo_noticia", nullable = false, length = 500)
    private String titulo;

    @Lob
    @Column(name = "subtitulo_noticia", columnDefinition = "MEDIUMTEXT")
    private String subtitulo;

    @Lob
    @Column(name = "texto_noticia", nullable = false, columnDefinition = "MEDIUMTEXT")
    private String texto;

    @Column(name = "imagem_noticia", length = 250)
    private String imagemPrincipal;

    @Column(length = 255)
    private String slug;

    @Column(name = "meta_title", length = 255)
    private String metaTitle;

    @Lob
    @Column(name = "meta_description", columnDefinition = "TEXT")
    private String metaDescription;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String keywords;

    @Column(name = "data_noticia")
    private LocalDateTime data;

    @Column(name = "tipo_noticia")
    private Integer tipo;

    private Integer destaque;

    @Column(name = "fonte_noticia", length = 50)
    private String fonteNoticia;

    @Column(name = "id_autor_noticia")
    private Long idAutorNoticia;

    @Embedded
    private NoticiaComplemento complemento = new NoticiaComplemento();
    @Column(name="criado_em") private LocalDateTime criadoEm;
    @Column(name="data_atualizacao") private LocalDateTime atualizadoEm;
    public NoticiaComplemento getComplemento() { return complemento; }
    public LocalDateTime getCriadoEm() { return criadoEm; }
    @PreUpdate void atualizarData() { atualizadoEm=LocalDateTime.now(java.time.ZoneId.of("America/Sao_Paulo")); }

    @PrePersist
    public void prePersist() {
        if (criadoEm==null) criadoEm=LocalDateTime.now(java.time.ZoneId.of("America/Sao_Paulo"));
        if (this.data == null) {
            this.data = LocalDateTime.now(java.time.ZoneId.of("America/Sao_Paulo"));
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getChapeu() { return chapeu; }
    public void setChapeu(String chapeu) { this.chapeu = chapeu; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getSubtitulo() { return subtitulo; }
    public void setSubtitulo(String subtitulo) { this.subtitulo = subtitulo; }

    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }

    public String getImagemPrincipal() { return imagemPrincipal; }
    public void setImagemPrincipal(String imagemPrincipal) { this.imagemPrincipal = imagemPrincipal; }

    public String getSlug() { return slug==null || slug.isBlank() ? complemento.getEnderecoLegado() : slug; }
    public void setSlug(String slug) { this.slug = slug; }

    public String getMetaTitle() { return metaTitle; }
    public void setMetaTitle(String metaTitle) { this.metaTitle = metaTitle; }

    public String getMetaDescription() { return metaDescription; }
    public void setMetaDescription(String metaDescription) { this.metaDescription = metaDescription; }

    public String getKeywords() { return keywords; }
    public void setKeywords(String keywords) { this.keywords = keywords; }

    public LocalDateTime getData() { return data; }
    public void setData(LocalDateTime data) { this.data = data; }

    public Integer getTipo() { return tipo; }
    public void setTipo(Integer tipo) { this.tipo = tipo; }

    public Integer getDestaque() { return destaque; }
    public void setDestaque(Integer destaque) { this.destaque = destaque; }

    public String getFonteNoticia() { return fonteNoticia; }
    public void setFonteNoticia(String fonteNoticia) { this.fonteNoticia = fonteNoticia; }

    public Long getIdAutorNoticia() { return idAutorNoticia; }
    public void setIdAutorNoticia(Long idAutorNoticia) { this.idAutorNoticia = idAutorNoticia; }
}
