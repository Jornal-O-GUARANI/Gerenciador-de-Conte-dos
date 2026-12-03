package br.com.amapadigital.gerenciador.integration;
import java.util.List;
public record ResultadoIntegracao(int criados,int atualizados,int ignorados,int erros,List<String> mensagens){
    public ResultadoIntegracao { mensagens=List.copyOf(mensagens); }
}
