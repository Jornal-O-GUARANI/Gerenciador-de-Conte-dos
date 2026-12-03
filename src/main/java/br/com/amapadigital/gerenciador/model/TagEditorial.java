package br.com.amapadigital.gerenciador.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="seo_tags")
public class TagEditorial {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_tag") private Long id;
    @Column(nullable=false,length=120) private String nome;
    @Column(nullable=false,length=120) private String slug;
    @Column(length=320) private String descricao;
    private boolean ativo=true;
    @Column(name="criado_em") private LocalDateTime criadoEm;
    public Long getId(){return id;}
    public String getNome(){return nome;}
    public void setNome(String value){nome=value;}
    public String getSlug(){return slug;}
    public void setSlug(String value){slug=value;}
    public String getDescricao(){return descricao;}
    public void setDescricao(String value){descricao=value;}
    public boolean isAtivo(){return ativo;}
    public void setAtivo(boolean value){ativo=value;}
    @PrePersist void criar(){criadoEm=LocalDateTime.now(java.time.ZoneId.of("America/Sao_Paulo"));}
}
