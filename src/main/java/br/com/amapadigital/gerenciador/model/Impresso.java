package br.com.amapadigital.gerenciador.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** Mapeamento do legado PHP; sem criacao automatica de tabela. */
@Entity
@Table(name="impressos")
public class Impresso {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id_impresso")
    private Long id;
    public Long getId() { return id; }
    public void setId(Long id) { this.id=id; }
    @Column(name="data_impresso")
    private LocalDate data;
    public LocalDate getData() { return data; }
    public void setData(LocalDate valor) { this.data=valor; }
    @Column(name="titulo_impresso", length=250)
    private String titulo;
    public String getTitulo() { return titulo; }
    public void setTitulo(String valor) { this.titulo=valor; }
    @Lob
    @Column(name="texto_impresso")
    private String texto;
    public String getTexto() { return texto; }
    public void setTexto(String valor) { this.texto=valor; }
    @Column(name="imagem_impresso", length=150)
    private String imagem;
    public String getImagem() { return imagem; }
    public void setImagem(String valor) { this.imagem=valor; }
    @Column(name="pdf", length=150)
    private String pdf;
    public String getPdf() { return pdf; }
    public void setPdf(String valor) { this.pdf=valor; }
    @Column(name="tipo_impresso")
    private Integer tipo;
    public Integer getTipo() { return tipo; }
    public void setTipo(Integer valor) { this.tipo=valor; }
}
