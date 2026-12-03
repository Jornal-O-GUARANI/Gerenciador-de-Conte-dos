package br.com.amapadigital.gerenciador.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
/** Colunas confirmadas na consulta de newsletter_inscritos.php; DDL precisa de validacao no ambiente. */
@Entity @Table(name="newsletter_inscritos")
public class NewsletterInscrito {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private String email;
    private String origem;
    private String ip;
    @Column(name="data_cadastro") private LocalDateTime dataCadastro;
    public Long getId(){return id;}
    public String getEmail(){return email;}
    public String getOrigem(){return origem;}
    public String getIp(){return ip;}
    public LocalDateTime getDataCadastro(){return dataCadastro;}
}
