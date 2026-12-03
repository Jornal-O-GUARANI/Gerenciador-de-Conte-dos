package br.com.amapadigital.gerenciador.controller;
import br.com.amapadigital.gerenciador.service.ImpressoService;
import br.com.amapadigital.gerenciador.dto.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/impressos")
public class ImpressoController {
    private final ImpressoService service;
    public ImpressoController(ImpressoService service) { this.service=service; }
    @GetMapping public PageResponse<ImpressoResponse> listar(@PageableDefault(size=20,sort="id",direction=Sort.Direction.DESC) Pageable page) {
        return PageResponse.from(service.listar(page).map(ImpressoResponse::from));
    }
    @GetMapping("/{id}") public ImpressoResponse buscar(@PathVariable Long id) { return ImpressoResponse.from(service.buscar(id)); }
    @PostMapping public ResponseEntity<ImpressoResponse> criar(@Valid @RequestBody ImpressoRequest dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ImpressoResponse.from(service.salvar(null,dados)));
    }
    @PutMapping("/{id}") public ImpressoResponse atualizar(@PathVariable Long id,@Valid @RequestBody ImpressoRequest dados) {
        return ImpressoResponse.from(service.salvar(id,dados));
    }
    @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id) { service.excluir(id);return ResponseEntity.noContent().build(); }
}
