package br.com.amapadigital.gerenciador.controller;
import br.com.amapadigital.gerenciador.service.VideoPublicitarioService;
import br.com.amapadigital.gerenciador.dto.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/videos-publicitarios")
public class VideoPublicitarioController {
    private final VideoPublicitarioService service;
    public VideoPublicitarioController(VideoPublicitarioService service) { this.service=service; }
    @GetMapping public PageResponse<VideoPublicitarioResponse> listar(@PageableDefault(size=20,sort="id",direction=Sort.Direction.DESC) Pageable page) {
        return PageResponse.from(service.listar(page).map(VideoPublicitarioResponse::from));
    }
    @GetMapping("/{id}") public VideoPublicitarioResponse buscar(@PathVariable Long id) { return VideoPublicitarioResponse.from(service.buscar(id)); }
    @PostMapping public ResponseEntity<VideoPublicitarioResponse> criar(@Valid @RequestBody VideoPublicitarioRequest dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(VideoPublicitarioResponse.from(service.salvar(null,dados)));
    }
    @PutMapping("/{id}") public VideoPublicitarioResponse atualizar(@PathVariable Long id,@Valid @RequestBody VideoPublicitarioRequest dados) {
        return VideoPublicitarioResponse.from(service.salvar(id,dados));
    }
    @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id) { service.excluir(id);return ResponseEntity.noContent().build(); }
}
