package br.com.amapadigital.gerenciador.service;
import br.com.amapadigital.gerenciador.integration.ResultadoAnalisePauta;
import java.util.*;
/** Decisao local testavel; importacao Gmail e execucao de IA pertencem a adaptadores. */
public final class PoliticaAgenteIA {
    private final Set<String> remetentes;
    private final int limiarPublicacao;
    public PoliticaAgenteIA(Set<String> remetentes,int limiarPublicacao){
        if(limiarPublicacao<0 || limiarPublicacao>100) throw new IllegalArgumentException("Limiar invalido.");
        this.remetentes=remetentes.stream().map(x->x.toLowerCase(Locale.ROOT)).collect(java.util.stream.Collectors.toUnmodifiableSet());this.limiarPublicacao=limiarPublicacao;
    }
    public boolean permitido(String remetente){
        if(remetente==null) return false;String email=remetente.trim();int a=email.lastIndexOf('<');int b=email.lastIndexOf('>');
        if(a>=0 && b>a) email=email.substring(a+1,b);return remetentes.contains(email.toLowerCase(Locale.ROOT));
    }
    public boolean relevante(ResultadoAnalisePauta r){return r.relevante() && r.relevanciaScore()>=50;}
    public boolean publicar(String remetente,ResultadoAnalisePauta r,boolean autorizado){
        return autorizado && permitido(remetente) && relevante(r) && r.publicarAutomatico() && r.relevanciaScore()>=limiarPublicacao;
    }
}
