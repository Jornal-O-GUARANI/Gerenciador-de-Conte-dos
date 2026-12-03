package br.com.amapadigital.gerenciador.controller;
import br.com.amapadigital.gerenciador.service.NewsletterService;
import br.com.amapadigital.gerenciador.model.NewsletterInscrito;
import br.com.amapadigital.gerenciador.dto.PageResponse;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;
@RestController
@RequestMapping("/api/newsletter")
public class NewsletterController {
    private final NewsletterService service;
    public NewsletterController(NewsletterService service){this.service=service;}
    @GetMapping public PageResponse<NewsletterInscrito> listar(@PageableDefault(size=20,sort="id",direction=Sort.Direction.DESC) Pageable page){return PageResponse.from(service.listar(page));}
    @GetMapping("/exportar") public ResponseEntity<StreamingResponseBody> exportar(){return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=\"newsletter_inscritos.csv\"")
        .contentType(MediaType.parseMediaType("text/csv;charset=UTF-8")).body(service::exportar);}
    @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){service.excluir(id);return ResponseEntity.noContent().build();}
}
