package br.com.amapadigital.gerenciador.controller;

import br.com.amapadigital.gerenciador.model.PautaIA;
import br.com.amapadigital.gerenciador.service.PautaIAService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ia/pautas")
public class PautaIAController {

    private final PautaIAService service;

    public PautaIAController(PautaIAService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PautaIA> criar(@jakarta.validation.Valid @RequestBody br.com.amapadigital.gerenciador.dto.PautaIARequest dados) {
        return ResponseEntity.status(org.springframework.http.HttpStatus.CREATED).body(service.criar(dados));
    }
    @GetMapping
    public List<PautaIA> listar(@RequestParam(required = false) String status) {
        return service.listar(status);
    }

    @GetMapping("/{id}")
    public PautaIA buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping("/{id}/descartar")
    public PautaIA descartar(@PathVariable Long id) {
        return service.atualizarStatus(id, "descartada");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
