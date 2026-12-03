package br.com.amapadigital.gerenciador.model;
import jakarta.persistence.*;
/** Colunas complementares da noticia PHP. Preserva galeria e campos obrigatorios do legado. */
@Embeddable
public class NoticiaComplemento {
    @Lob
    @Column(name="autor_noticia")
    private String autor="";
    public String getAutor(){return autor;}
    public void setAutor(String valor){autor=valor;}
    @Column(name="noticia",length=255)
    private String enderecoLegado="";
    public String getEnderecoLegado(){return enderecoLegado;}
    public void setEnderecoLegado(String valor){enderecoLegado=valor;}
    @Column(name="categoria_noticia")
    private Integer categoriaLegada=0;
    public Integer getCategoriaLegada(){return categoriaLegada;}
    public void setCategoriaLegada(Integer valor){categoriaLegada=valor;}
    @Column(name="imagem2_noticia",length=250)
    private String imagem2="";
    public String getImagem2(){return imagem2;}
    public void setImagem2(String valor){imagem2=valor;}
    @Column(name="imagem3_noticia",length=150)
    private String imagem3="";
    public String getImagem3(){return imagem3;}
    public void setImagem3(String valor){imagem3=valor;}
    @Column(name="imagem4_noticia",length=150)
    private String imagem4="";
    public String getImagem4(){return imagem4;}
    public void setImagem4(String valor){imagem4=valor;}
    @Column(name="imagem5_noticia",length=150)
    private String imagem5="";
    public String getImagem5(){return imagem5;}
    public void setImagem5(String valor){imagem5=valor;}
    @Column(name="imagem6_noticia",length=150)
    private String imagem6="";
    public String getImagem6(){return imagem6;}
    public void setImagem6(String valor){imagem6=valor;}
    @Column(name="imagem7_noticia",length=150)
    private String imagem7="";
    public String getImagem7(){return imagem7;}
    public void setImagem7(String valor){imagem7=valor;}
    @Column(name="imagem8_noticia",length=150)
    private String imagem8="";
    public String getImagem8(){return imagem8;}
    public void setImagem8(String valor){imagem8=valor;}
    @Column(name="imagem9_noticia",length=150)
    private String imagem9="";
    public String getImagem9(){return imagem9;}
    public void setImagem9(String valor){imagem9=valor;}
    @Column(name="imagem10_noticia",length=150)
    private String imagem10="";
    public String getImagem10(){return imagem10;}
    public void setImagem10(String valor){imagem10=valor;}
    @Column(name="imagem11_noticia",length=150)
    private String imagem11="";
    public String getImagem11(){return imagem11;}
    public void setImagem11(String valor){imagem11=valor;}
    @Column(name="legenda_noticia",length=250)
    private String legenda1="";
    public String getLegenda1(){return legenda1;}
    public void setLegenda1(String valor){legenda1=valor;}
    @Column(name="legenda2_noticia",length=250)
    private String legenda2="";
    public String getLegenda2(){return legenda2;}
    public void setLegenda2(String valor){legenda2=valor;}
    @Column(name="legenda3_noticia",length=250)
    private String legenda3="";
    public String getLegenda3(){return legenda3;}
    public void setLegenda3(String valor){legenda3=valor;}
    @Column(name="legenda4_noticia",length=250)
    private String legenda4="";
    public String getLegenda4(){return legenda4;}
    public void setLegenda4(String valor){legenda4=valor;}
    @Column(name="legenda5_noticia",length=250)
    private String legenda5="";
    public String getLegenda5(){return legenda5;}
    public void setLegenda5(String valor){legenda5=valor;}
    @Column(name="legenda6_noticia",length=250)
    private String legenda6="";
    public String getLegenda6(){return legenda6;}
    public void setLegenda6(String valor){legenda6=valor;}
    @Column(name="legenda7_noticia",length=250)
    private String legenda7="";
    public String getLegenda7(){return legenda7;}
    public void setLegenda7(String valor){legenda7=valor;}
    @Column(name="legenda8_noticia",length=250)
    private String legenda8="";
    public String getLegenda8(){return legenda8;}
    public void setLegenda8(String valor){legenda8=valor;}
    @Column(name="legenda9_noticia",length=250)
    private String legenda9="";
    public String getLegenda9(){return legenda9;}
    public void setLegenda9(String valor){legenda9=valor;}
    @Column(name="legenda10_noticia",length=250)
    private String legenda10="";
    public String getLegenda10(){return legenda10;}
    public void setLegenda10(String valor){legenda10=valor;}
    @Lob
    @Column(name="iframe_noticia")
    private String iframe="";
    public String getIframe(){return iframe;}
    public void setIframe(String valor){iframe=valor;}
    @Column(name="link_noticia",length=250)
    private String link1="";
    public String getLink1(){return link1;}
    public void setLink1(String valor){link1=valor;}
    @Column(name="link2_noticia",length=250)
    private String link2="";
    public String getLink2(){return link2;}
    public void setLink2(String valor){link2=valor;}
    @Column(name="link3_noticia",length=250)
    private String link3="";
    public String getLink3(){return link3;}
    public void setLink3(String valor){link3=valor;}
    @Column(name="alt_imagem1",length=250)
    private String altImagem1="";
    public String getAltImagem1(){return altImagem1;}
    public void setAltImagem1(String valor){altImagem1=valor;}
    @Column(name="alt_imagem2",length=250)
    private String altImagem2="";
    public String getAltImagem2(){return altImagem2;}
    public void setAltImagem2(String valor){altImagem2=valor;}
    @Column(name="title_imagem1",length=250)
    private String titleImagem1="";
    public String getTitleImagem1(){return titleImagem1;}
    public void setTitleImagem1(String valor){titleImagem1=valor;}
    @Column(name="title_imagem2",length=250)
    private String titleImagem2="";
    public String getTitleImagem2(){return titleImagem2;}
    public void setTitleImagem2(String valor){titleImagem2=valor;}
}
