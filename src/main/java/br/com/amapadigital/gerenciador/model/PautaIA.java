package br.com.amapadigital.gerenciador.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ia_pautas_email")
public class PautaIA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "gmail_message_id", length = 255)
    private String gmailMessageId;

    @Column(length = 255)
    private String remetente;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String assunto;

    @Lob
    @Column(name = "corpo_original", columnDefinition = "LONGTEXT")
    private String corpoOriginal;

    @Lob
    @Column(name = "titulo_sugerido", columnDefinition = "TEXT")
    private String tituloSugerido;

    @Lob
    @Column(name = "subtitulo_sugerido", columnDefinition = "TEXT")
    private String subtituloSugerido;

    @Lob
    @Column(name = "texto_sugerido", columnDefinition = "LONGTEXT")
    private String textoSugerido;

    @Column(length = 255)
    private String chapeu;

    @Column(name = "tipo_noticia")
    private Integer tipoNoticia = 1;

    private Integer destaque = 0;

    @Column(name = "fonte_noticia", length = 255)
    private String fonteNoticia;

    @Column(name = "credito_imagem", length = 255)
    private String creditoImagem;

    @Column(name = "imagem_anexo", length = 255)
    private String imagemAnexo;

    @Column(length = 30)
    private String status = "pendente";

    @Column(name = "relevancia_score")
    private Integer relevanciaScore = 0;

    @Lob
    @Column(name = "relevancia_motivo", columnDefinition = "TEXT")
    private String relevanciaMotivo;

    @Lob
    @Column(name = "resumo_ia", columnDefinition = "TEXT")
    private String resumoIa;

    @Column(name = "meta_title", length = 255)
    private String metaTitle;

    @Lob
    @Column(name = "meta_description", columnDefinition = "TEXT")
    private String metaDescription;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String keywords;

    @Column(name = "id_noticia")
    private Long idNoticia;

    @Column(name = "criado_em")
    private LocalDateTime criadoEm;

    @Column(name = "atualizado_em")
    private LocalDateTime atualizadoEm;

    @Lob @Column(name="imagens_email",columnDefinition="LONGTEXT") private String imagensEmail;
    @Lob private String erro;
    @Column(name="publicar_automatico") private Integer publicarAutomatico=0;
    public String getImagensEmail(){return imagensEmail;}
    public void setImagensEmail(String value){imagensEmail=value;}
    public String getErro(){return erro;}
    public void setErro(String value){erro=value;}
    public Integer getPublicarAutomatico(){return publicarAutomatico;}
    public void setPublicarAutomatico(Integer value){publicarAutomatico=value;}
    @PrePersist
    public void prePersist() {
        if (this.criadoEm == null) {
            this.criadoEm = LocalDateTime.now(java.time.ZoneId.of("America/Sao_Paulo"));
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.atualizadoEm = LocalDateTime.now(java.time.ZoneId.of("America/Sao_Paulo"));
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getGmailMessageId() { return gmailMessageId; }
    public void setGmailMessageId(String gmailMessageId) { this.gmailMessageId = gmailMessageId; }

    public String getRemetente() { return remetente; }
    public void setRemetente(String remetente) { this.remetente = remetente; }

    public String getAssunto() { return assunto; }
    public void setAssunto(String assunto) { this.assunto = assunto; }

    public String getCorpoOriginal() { return corpoOriginal; }
    public void setCorpoOriginal(String corpoOriginal) { this.corpoOriginal = corpoOriginal; }

    public String getTituloSugerido() { return tituloSugerido; }
    public void setTituloSugerido(String tituloSugerido) { this.tituloSugerido = tituloSugerido; }

    public String getSubtituloSugerido() { return subtituloSugerido; }
    public void setSubtituloSugerido(String subtituloSugerido) { this.subtituloSugerido = subtituloSugerido; }

    public String getTextoSugerido() { return textoSugerido; }
    public void setTextoSugerido(String textoSugerido) { this.textoSugerido = textoSugerido; }

    public String getChapeu() { return chapeu; }
    public void setChapeu(String chapeu) { this.chapeu = chapeu; }

    public Integer getTipoNoticia() { return tipoNoticia; }
    public void setTipoNoticia(Integer tipoNoticia) { this.tipoNoticia = tipoNoticia; }

    public Integer getDestaque() { return destaque; }
    public void setDestaque(Integer destaque) { this.destaque = destaque; }

    public String getFonteNoticia() { return fonteNoticia; }
    public void setFonteNoticia(String fonteNoticia) { this.fonteNoticia = fonteNoticia; }

    public String getCreditoImagem() { return creditoImagem; }
    public void setCreditoImagem(String creditoImagem) { this.creditoImagem = creditoImagem; }

    public String getImagemAnexo() { return imagemAnexo; }
    public void setImagemAnexo(String imagemAnexo) { this.imagemAnexo = imagemAnexo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getRelevanciaScore() { return relevanciaScore; }
    public void setRelevanciaScore(Integer relevanciaScore) { this.relevanciaScore = relevanciaScore; }

    public String getRelevanciaMotivo() { return relevanciaMotivo; }
    public void setRelevanciaMotivo(String relevanciaMotivo) { this.relevanciaMotivo = relevanciaMotivo; }

    public String getResumoIa() { return resumoIa; }
    public void setResumoIa(String resumoIa) { this.resumoIa = resumoIa; }

    public String getMetaTitle() { return metaTitle; }
    public void setMetaTitle(String metaTitle) { this.metaTitle = metaTitle; }

    public String getMetaDescription() { return metaDescription; }
    public void setMetaDescription(String metaDescription) { this.metaDescription = metaDescription; }

    public String getKeywords() { return keywords; }
    public void setKeywords(String keywords) { this.keywords = keywords; }

    public Long getIdNoticia() { return idNoticia; }
    public void setIdNoticia(Long idNoticia) { this.idNoticia = idNoticia; }

    public LocalDateTime getCriadoEm() { return criadoEm; }
    public void setCriadoEm(LocalDateTime criadoEm) { this.criadoEm = criadoEm; }

    public LocalDateTime getAtualizadoEm() { return atualizadoEm; }
    public void setAtualizadoEm(LocalDateTime atualizadoEm) { this.atualizadoEm = atualizadoEm; }
}
