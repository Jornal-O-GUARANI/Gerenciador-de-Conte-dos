package br.com.amapadigital.gerenciador.dto;
import br.com.amapadigital.gerenciador.model.Editoria;
public record EditoriaResponse(Integer id,String nome,String slug,String descricao,boolean ativa) {
    public static EditoriaResponse from(Editoria e){return new EditoriaResponse(e.getId(),e.getNome(),e.getSlug(),e.getDescricao(),e.isAtiva());}
}
