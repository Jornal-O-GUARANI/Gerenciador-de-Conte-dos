package br.com.amapadigital.gerenciador.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** Mapeamento do legado PHP; sem criacao automatica de tabela. */
@Entity
@Table(name="videos_publicitarios")
public class VideoPublicitario {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id_video")
    private Long id;
    public Long getId() { return id; }
    public void setId(Long id) { this.id=id; }
    @Column(name="data_video")
    private LocalDate data;
    public LocalDate getData() { return data; }
    public void setData(LocalDate valor) { this.data=valor; }
    @Column(name="titulo_video", length=250)
    private String titulo;
    public String getTitulo() { return titulo; }
    public void setTitulo(String valor) { this.titulo=valor; }
    @Column(name="src_video", length=250)
    private String src;
    public String getSrc() { return src; }
    public void setSrc(String valor) { this.src=valor; }
    @Column(name="link_video", length=250)
    private String link;
    public String getLink() { return link; }
    public void setLink(String valor) { this.link=valor; }
    @Column(name="imagem_video", length=250)
    private String imagem;
    public String getImagem() { return imagem; }
    public void setImagem(String valor) { this.imagem=valor; }
    @Column(name="disposicao_video")
    private Integer disposicao;
    public Integer getDisposicao() { return disposicao; }
    public void setDisposicao(Integer valor) { this.disposicao=valor; }
    @Column(name="video_video", length=250)
    private String video;
    public String getVideo() { return video; }
    public void setVideo(String valor) { this.video=valor; }
}
