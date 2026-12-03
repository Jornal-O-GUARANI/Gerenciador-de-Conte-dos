package br.com.amapadigital.gerenciador.model;

import jakarta.persistence.*;

@Entity
@Table(name = "articulista")
public class Articulista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_articulista")
    private Long idArticulista;

    @Column(name = "nome_articulista", nullable = false, length = 255)
    private String nomeArticulista;

    @Column(name = "pagina_articulista", length = 255)
    private String paginaArticulista;

    @Lob
    @Column(name = "dados_articulista", columnDefinition = "TEXT")
    private String dadosArticulista;

    @Column(name = "foto_articulista", length = 255)
    private String fotoArticulista;

    @Column(length = 255)
    private String facebook;

    @Column(length = 255)
    private String twitter;

    @Column(length = 255)
    private String google;

    @Column(length = 255)
    private String instagram;

    public Long getIdArticulista() { return idArticulista; }
    public void setIdArticulista(Long idArticulista) { this.idArticulista = idArticulista; }

    public String getNomeArticulista() { return nomeArticulista; }
    public void setNomeArticulista(String nomeArticulista) { this.nomeArticulista = nomeArticulista; }

    public String getPaginaArticulista() { return paginaArticulista; }
    public void setPaginaArticulista(String paginaArticulista) { this.paginaArticulista = paginaArticulista; }

    public String getDadosArticulista() { return dadosArticulista; }
    public void setDadosArticulista(String dadosArticulista) { this.dadosArticulista = dadosArticulista; }

    public String getFotoArticulista() { return fotoArticulista; }
    public void setFotoArticulista(String fotoArticulista) { this.fotoArticulista = fotoArticulista; }

    public String getFacebook() { return facebook; }
    public void setFacebook(String facebook) { this.facebook = facebook; }

    public String getTwitter() { return twitter; }
    public void setTwitter(String twitter) { this.twitter = twitter; }

    public String getGoogle() { return google; }
    public void setGoogle(String google) { this.google = google; }

    public String getInstagram() { return instagram; }
    public void setInstagram(String instagram) { this.instagram = instagram; }
}
