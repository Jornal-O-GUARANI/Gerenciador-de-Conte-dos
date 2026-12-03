package br.com.amapadigital.gerenciador.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="ia_gmail_ignorados")
public class GmailIgnorado {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="gmail_message_id",nullable=false,unique=true,length=255) private String messageId;
    @Column(length=255) private String motivo;
    @Column(name="criado_em") private LocalDateTime criadoEm;
    public Long getId(){return id;}
    public String getMessageId(){return messageId;}
    public void setMessageId(String value){messageId=value;}
    public String getMotivo(){return motivo;}
    public void setMotivo(String value){motivo=value;}
    @PrePersist void criar(){criadoEm=LocalDateTime.now(java.time.ZoneId.of("America/Sao_Paulo"));}
}
