package br.com.amapadigital.gerenciador.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** Mapeamento do legado PHP; sem criacao automatica de tabela. */
@Entity
@Table(name="noticia_autores")
public class AutorNoticia {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id_autor_noticia")
    private Long id;
    public Long getId() { return id; }
    public void setId(Long id) { this.id=id; }
    @Column(name="nome_autor", length=180)
    private String nome;
    public String getNome() { return nome; }
    public void setNome(String valor) { this.nome=valor; }
    @Column(name="slug_autor", length=180)
    private String slug;
    public String getSlug() { return slug; }
    public void setSlug(String valor) { this.slug=valor; }
    @Lob
    @Column(name="descricao_autor")
    private String descricao;
    public String getDescricao() { return descricao; }
    public void setDescricao(String valor) { this.descricao=valor; }
    @Column(name="foto_autor", length=255)
    private String foto;
    public String getFoto() { return foto; }
    public void setFoto(String valor) { this.foto=valor; }
    @Column(name="facebook", length=255)
    private String facebook;
    public String getFacebook() { return facebook; }
    public void setFacebook(String valor) { this.facebook=valor; }
    @Column(name="twitter", length=255)
    private String twitter;
    public String getTwitter() { return twitter; }
    public void setTwitter(String valor) { this.twitter=valor; }
    @Column(name="instagram", length=255)
    private String instagram;
    public String getInstagram() { return instagram; }
    public void setInstagram(String valor) { this.instagram=valor; }
    @Column(name="linkedin", length=255)
    private String linkedin;
    public String getLinkedin() { return linkedin; }
    public void setLinkedin(String valor) { this.linkedin=valor; }
    @Column(name="site", length=255)
    private String site;
    public String getSite() { return site; }
    public void setSite(String valor) { this.site=valor; }
    @Column(name="ativo")
    private Boolean ativo;
    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean valor) { this.ativo=valor; }
    @Column(name="criado_em") private LocalDateTime criadoEm;
    public LocalDateTime getCriadoEm() { return criadoEm; }
    @Column(name="atualizado_em") private LocalDateTime atualizadoEm;
    public LocalDateTime getAtualizadoEm() { return atualizadoEm; }
    @PrePersist void criar() { criadoEm=LocalDateTime.now(java.time.ZoneId.of("America/Sao_Paulo")); }
    @PreUpdate void atualizar() { atualizadoEm=LocalDateTime.now(java.time.ZoneId.of("America/Sao_Paulo")); }
}
