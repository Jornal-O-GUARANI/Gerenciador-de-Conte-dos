package br.com.amapadigital.gerenciador.controller;
import br.com.amapadigital.gerenciador.dto.*;
import br.com.amapadigital.gerenciador.service.ArtigoService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/artigos")
public class ArtigoController {
    private final ArtigoService service;
    public ArtigoController(ArtigoService service) { this.service = service; }
    @GetMapping
    public List<ArtigoResponse> listar(@RequestParam(required=false) Long idArticulista) {
        return service.listar(idArticulista).stream().map(ArtigoResponse::from).toList();
    }
    @GetMapping("/{id}")
    public ArtigoResponse buscar(@PathVariable Long id) { return ArtigoResponse.from(service.buscar(id)); }
    @PostMapping
    public ResponseEntity<ArtigoResponse> criar(@Valid @RequestBody ArtigoRequest dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ArtigoResponse.from(service.salvar(null, dados)));
    }
    @PutMapping("/{id}")
    public ArtigoResponse atualizar(@PathVariable Long id, @Valid @RequestBody ArtigoRequest dados) {
        return ArtigoResponse.from(service.salvar(id, dados));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) { service.excluir(id); return ResponseEntity.noContent().build(); }
}
