package br.com.amapadigital.gerenciador.controller;
import br.com.amapadigital.gerenciador.service.CatalogoFuncionalidadesService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/funcionalidades")
public class CatalogoFuncionalidadesController {
    private final CatalogoFuncionalidadesService service;
    public CatalogoFuncionalidadesController(CatalogoFuncionalidadesService service){this.service=service;}
    @GetMapping public List<CatalogoFuncionalidadesService.Funcionalidade> listar(){return service.listar();}
}
