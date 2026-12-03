package br.com.amapadigital.gerenciador.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="ia_comandos")
public class ComandoIA {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="id_usuario",nullable=false) private Long idUsuario;
    @Lob @Column(nullable=false) private String comando;
    private Integer ordem;
    @Column(name="criado_em") private LocalDateTime criadoEm;
    @PrePersist void criar(){criadoEm=LocalDateTime.now(java.time.ZoneId.of("America/Sao_Paulo"));}
    public Long getId(){return id;}
    public Long getIdUsuario(){return idUsuario;}
    public void setIdUsuario(Long value){idUsuario=value;}
    public String getComando(){return comando;}
    public void setComando(String value){comando=value;}
    public Integer getOrdem(){return ordem;}
    public void setOrdem(Integer value){ordem=value;}
}
