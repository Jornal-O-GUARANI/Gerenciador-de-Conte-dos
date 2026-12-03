package br.com.amapadigital.gerenciador.controller;
import br.com.amapadigital.gerenciador.dto.*;
import br.com.amapadigital.gerenciador.service.EditoriaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/editorias")
public class EditoriaController {
    private final EditoriaService service;
    public EditoriaController(EditoriaService service){this.service=service;}
    @GetMapping public PageResponse<EditoriaResponse> listar(@RequestParam(defaultValue="false") boolean incluirInativas,
        @PageableDefault(size=100,sort="nome") Pageable page){return PageResponse.from(service.listar(incluirInativas,page).map(EditoriaResponse::from));}
    @GetMapping("/{id}") public EditoriaResponse buscar(@PathVariable Integer id){return EditoriaResponse.from(service.buscar(id));}
    @PostMapping public ResponseEntity<EditoriaResponse> criar(@Valid @RequestBody EditoriaRequest dados){
        return ResponseEntity.status(HttpStatus.CREATED).body(EditoriaResponse.from(service.salvar(null,dados)));}
    @PutMapping("/{id}") public EditoriaResponse atualizar(@PathVariable Integer id,@Valid @RequestBody EditoriaRequest dados){
        return EditoriaResponse.from(service.salvar(id,dados));}
    /** Desativacao preserva o codigo referenciado pelas noticias antigas. */
    @DeleteMapping("/{id}") public ResponseEntity<Void> desativar(@PathVariable Integer id){service.desativar(id);return ResponseEntity.noContent().build();}
}
