package br.com.amapadigital.gerenciador.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/** Categoria editorial. O id preserva o codigo usado em noticia.tipo_noticia. */
@Entity
@Table(name="editorias",uniqueConstraints={@UniqueConstraint(columnNames="slug"),@UniqueConstraint(columnNames="nome")})
public class Editoria {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer id;
    @Column(nullable=false,length=100) private String nome;
    @Column(nullable=false,length=120) private String slug;
    @Column(length=1000) private String descricao;
    @Column(nullable=false) private boolean ativa=true;
    @Column(name="criado_em",nullable=false,updatable=false) private LocalDateTime criadoEm;
    @Column(name="atualizado_em") private LocalDateTime atualizadoEm;
    public Editoria() {}
    public Editoria(Integer id,String nome,String slug) { this.id=id;this.nome=nome;this.slug=slug; }
    @PrePersist void criar() { criadoEm=LocalDateTime.now(java.time.ZoneId.of("America/Sao_Paulo")); }
    @PreUpdate void atualizar() { atualizadoEm=LocalDateTime.now(java.time.ZoneId.of("America/Sao_Paulo")); }
    public Integer getId(){return id;}
    public String getNome(){return nome;}
    public void setNome(String nome){this.nome=nome;}
    public String getSlug(){return slug;}
    public void setSlug(String slug){this.slug=slug;}
    public String getDescricao(){return descricao;}
    public void setDescricao(String descricao){this.descricao=descricao;}
    public boolean isAtiva(){return ativa;}
    public void setAtiva(boolean ativa){this.ativa=ativa;}
}
