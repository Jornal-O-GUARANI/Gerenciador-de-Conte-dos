package br.com.amapadigital.gerenciador.service;
import br.com.amapadigital.gerenciador.model.AcaoEditor;
import com.fasterxml.jackson.databind.*;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class AssistenteEditorService {
    private final ObjectMapper mapper;
    public AssistenteEditorService(ObjectMapper mapper){this.mapper=mapper;}
    /** Filtra tool calls como ia_editor_tools.php, sem executar acoes automaticamente. */
    public List<AcaoEditor> filtrar(JsonNode toolCalls){
        if(toolCalls==null || !toolCalls.isArray()) return List.of();
        List<AcaoEditor> result=new ArrayList<>();int count=0;
        for(JsonNode call:toolCalls){
            if(count++>=10) break;
            JsonNode function=call.path("function");JsonNode args=function.path("arguments");
            if(args.isTextual()){try{args=mapper.readTree(args.textValue());}catch(Exception ignored){continue;}}
            if(args==null || !args.isObject()) continue;
            String nome=function.path("name").asText();
            if("preencher_campo".equals(nome) && args.path("valor").isTextual()){
                try{var campo=AcaoEditor.Campo.valueOf(args.path("campo").asText().toUpperCase(Locale.ROOT));result.add(new AcaoEditor.PreencherCampo(campo,args.get("valor").textValue()));}
                catch(IllegalArgumentException ignored){}
            }else if("remover_do_texto".equals(nome) && args.path("trecho").isTextual() && !args.path("trecho").asText().isBlank()){
                result.add(new AcaoEditor.RemoverTrecho(args.get("trecho").textValue()));
            }
        }
        return List.copyOf(result);
    }
}
