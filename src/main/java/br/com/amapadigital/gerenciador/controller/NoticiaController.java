package br.com.amapadigital.gerenciador.controller;

import br.com.amapadigital.gerenciador.dto.NoticiaRequest;
import br.com.amapadigital.gerenciador.dto.NoticiaResponse;
import jakarta.validation.Valid;
import br.com.amapadigital.gerenciador.dto.PageResponse;
import br.com.amapadigital.gerenciador.service.NoticiaService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/noticias")
public class NoticiaController {

    private final NoticiaService service;

    public NoticiaController(NoticiaService service) {
        this.service = service;
    }

    @GetMapping
    public PageResponse<NoticiaResponse> listar(
            @PageableDefault(size = 20, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return PageResponse.from(service.listarTodas(pageable).map(NoticiaResponse::from));
    }

    @GetMapping("/{id}")
    public NoticiaResponse buscar(@PathVariable Long id) {
        return NoticiaResponse.from(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<NoticiaResponse> criar(@Valid @RequestBody NoticiaRequest noticia) {
        return ResponseEntity.status(HttpStatus.CREATED).body(NoticiaResponse.from(service.salvar(noticia)));
    }

    @RequestMapping(value = "/{id}", method = {RequestMethod.PUT, RequestMethod.PATCH})
    public NoticiaResponse atualizar(@PathVariable Long id, @Valid @RequestBody NoticiaRequest noticia) {
        return NoticiaResponse.from(service.atualizar(id, noticia));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
