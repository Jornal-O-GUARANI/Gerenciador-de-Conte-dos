package br.com.amapadigital.gerenciador.controller;
import br.com.amapadigital.gerenciador.dto.*;
import br.com.amapadigital.gerenciador.service.ArticulistaService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/articulistas")
public class ArticulistaController {
    private final ArticulistaService service;
    public ArticulistaController(ArticulistaService service) { this.service = service; }
    @GetMapping
    public List<ArticulistaResponse> listar() {
        return service.listar().stream().map(ArticulistaResponse::from).toList();
    }
    @GetMapping("/{id}")
    public ArticulistaResponse buscar(@PathVariable Long id) { return ArticulistaResponse.from(service.buscar(id)); }
    @PostMapping
    public ResponseEntity<ArticulistaResponse> criar(@Valid @RequestBody ArticulistaRequest dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ArticulistaResponse.from(service.salvar(null, dados)));
    }
    @PutMapping("/{id}")
    public ArticulistaResponse atualizar(@PathVariable Long id, @Valid @RequestBody ArticulistaRequest dados) {
        return ArticulistaResponse.from(service.salvar(id, dados));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) { service.excluir(id); return ResponseEntity.noContent().build(); }
}
