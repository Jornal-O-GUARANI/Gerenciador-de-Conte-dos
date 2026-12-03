package br.com.amapadigital.gerenciador.controller;
import br.com.amapadigital.gerenciador.service.GaleriaNoticiaService;
import br.com.amapadigital.gerenciador.dto.NoticiaResponse;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/noticias/{id}/galeria")
public class GaleriaNoticiaController {
    private final GaleriaNoticiaService service;
    public GaleriaNoticiaController(GaleriaNoticiaService service){this.service=service;}
    @GetMapping public List<GaleriaNoticiaService.Imagem> listar(@PathVariable Long id){return service.listar(id);}
    @PostMapping("/{posicao}/principal") public NoticiaResponse promover(@PathVariable Long id,@PathVariable int posicao){return service.promover(id,posicao);}
}
