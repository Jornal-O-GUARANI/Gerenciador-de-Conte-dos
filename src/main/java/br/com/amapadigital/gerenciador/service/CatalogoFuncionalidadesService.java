package br.com.amapadigital.gerenciador.service;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import java.util.List;
import java.io.IOException;
@Service
public class CatalogoFuncionalidadesService {
    public record Funcionalidade(String codigo,String nome,String status,List<String> classes,List<String> arquivosPhp,String observacoes){}
    private final List<Funcionalidade> funcionalidades;
    public CatalogoFuncionalidadesService(ObjectMapper mapper) throws IOException {
        try(var stream=new ClassPathResource("catalogo-funcionalidades.json").getInputStream()){
            funcionalidades=List.copyOf(mapper.readValue(stream,new TypeReference<List<Funcionalidade>>(){}));
        }
    }
    public List<Funcionalidade> listar(){return funcionalidades;}
}
