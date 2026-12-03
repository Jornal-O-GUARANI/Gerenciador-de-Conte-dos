package br.com.amapadigital.gerenciador.controller;
import br.com.amapadigital.gerenciador.service.ComandoIAService;
import br.com.amapadigital.gerenciador.model.ComandoIA;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
@RestController
@RequestMapping("/api/ia/comandos")
public class ComandoIAController {
    private final ComandoIAService service;
    public ComandoIAController(ComandoIAService service){this.service=service;}
    public record Request(@NotBlank @Size(max=10000) String comando){}
    @GetMapping public List<ComandoIA> listar(Principal principal){return service.listar(principal.getName());}
    @GetMapping("/padroes") public List<String> padroes(){return service.padroes();}
    @PostMapping public ResponseEntity<ComandoIA> salvar(Principal principal,@Valid @RequestBody Request dados){return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(principal.getName(),dados.comando()));}
    @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(Principal principal,@PathVariable Long id){service.excluir(principal.getName(),id);return ResponseEntity.noContent().build();}
}
