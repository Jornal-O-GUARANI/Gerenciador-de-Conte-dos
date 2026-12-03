package br.com.amapadigital.gerenciador.service;

import br.com.amapadigital.gerenciador.model.PautaIA;
import br.com.amapadigital.gerenciador.repository.PautaIARepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PautaIAService {

    private final PautaIARepository repository;

    public PautaIAService(PautaIARepository repository) {
        this.repository = repository;
    }

    public List<PautaIA> listar(String status) {
        if (status != null && !status.isBlank()) {
            return repository.findByStatusOrderByCriadoEmDesc(status);
        }
        return repository.findAll();
    }

    public PautaIA buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pauta nao encontrada."));
    }

    @Transactional
    public PautaIA criar(br.com.amapadigital.gerenciador.dto.PautaIARequest dados) {
        if((dados.assunto()==null || dados.assunto().isBlank()) && (dados.corpoOriginal()==null || dados.corpoOriginal().isBlank()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Informe assunto ou corpo da pauta.");
        PautaIA pauta=new PautaIA();pauta.setRemetente(dados.remetente());pauta.setAssunto(dados.assunto());
        pauta.setCorpoOriginal(dados.corpoOriginal());pauta.setImagemAnexo(dados.imagemAnexo());return repository.save(pauta);
    }
    @Transactional
    public PautaIA atualizarStatus(Long id, String novoStatus) {
        PautaIA pauta = buscarPorId(id);
        if (!"descartada".equals(novoStatus)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Status invalido.");
        if (pauta.getIdNoticia() != null || "publicada".equals(pauta.getStatus()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Pauta publicada nao pode ser descartada.");
        pauta.setStatus(novoStatus);
        return repository.save(pauta);
    }

    @Transactional
    public void excluir(Long id) {
        repository.delete(buscarPorId(id));
    }
}
