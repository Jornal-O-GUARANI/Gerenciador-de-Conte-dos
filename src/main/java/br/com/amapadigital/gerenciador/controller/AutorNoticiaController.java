package br.com.amapadigital.gerenciador.controller;
import br.com.amapadigital.gerenciador.service.AutorNoticiaService;
import br.com.amapadigital.gerenciador.dto.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/autores-noticia")
public class AutorNoticiaController {
    private final AutorNoticiaService service;
    public AutorNoticiaController(AutorNoticiaService service) { this.service=service; }
    @GetMapping public PageResponse<AutorNoticiaResponse> listar(@PageableDefault(size=20,sort="id",direction=Sort.Direction.DESC) Pageable page) {
        return PageResponse.from(service.listar(page).map(AutorNoticiaResponse::from));
    }
    @GetMapping("/{id}") public AutorNoticiaResponse buscar(@PathVariable Long id) { return AutorNoticiaResponse.from(service.buscar(id)); }
    @PostMapping public ResponseEntity<AutorNoticiaResponse> criar(@Valid @RequestBody AutorNoticiaRequest dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(AutorNoticiaResponse.from(service.salvar(null,dados)));
    }
    @PutMapping("/{id}") public AutorNoticiaResponse atualizar(@PathVariable Long id,@Valid @RequestBody AutorNoticiaRequest dados) {
        return AutorNoticiaResponse.from(service.salvar(id,dados));
    }
    @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id) { service.excluir(id);return ResponseEntity.noContent().build(); }
}
