package br.com.amapadigital.gerenciador.model;

import jakarta.persistence.*;

@Entity
@Table(name = "artigo")
public class Artigo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_artigo")
    private Long idArtigo;

    @Column(name = "titulo_artigo", nullable = false, length = 255)
    private String tituloArtigo;

    @Column(name = "id_articulista", nullable = false)
    private Long idArticulista;

    @Lob
    @Column(name = "texto_artigo", columnDefinition = "TEXT")
    private String textoArtigo;

    @Column(name = "foto_artigo", length = 255)
    private String fotoArtigo;

    public Long getIdArtigo() { return idArtigo; }
    public void setIdArtigo(Long idArtigo) { this.idArtigo = idArtigo; }

    public String getTituloArtigo() { return tituloArtigo; }
    public void setTituloArtigo(String tituloArtigo) { this.tituloArtigo = tituloArtigo; }

    public Long getIdArticulista() { return idArticulista; }
    public void setIdArticulista(Long idArticulista) { this.idArticulista = idArticulista; }

    public String getTextoArtigo() { return textoArtigo; }
    public void setTextoArtigo(String textoArtigo) { this.textoArtigo = textoArtigo; }

    public String getFotoArtigo() { return fotoArtigo; }
    public void setFotoArtigo(String fotoArtigo) { this.fotoArtigo = fotoArtigo; }
}
