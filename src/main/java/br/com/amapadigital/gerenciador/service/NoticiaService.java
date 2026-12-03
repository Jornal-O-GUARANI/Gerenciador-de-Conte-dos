package br.com.amapadigital.gerenciador.service;

import br.com.amapadigital.gerenciador.model.Noticia;
import br.com.amapadigital.gerenciador.dto.NoticiaRequest;
import br.com.amapadigital.gerenciador.repository.NoticiaRepository;
import br.com.amapadigital.gerenciador.security.HtmlContent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.text.Normalizer;
import java.util.Locale;

@Service
public class NoticiaService {
    private final NoticiaRepository repository;
    private final br.com.amapadigital.gerenciador.repository.EditoriaRepository editorias;
    public NoticiaService(NoticiaRepository repository, br.com.amapadigital.gerenciador.repository.EditoriaRepository editorias) {
        this.repository=repository;this.editorias=editorias;
    }

    @Transactional(readOnly = true)
    public Page<Noticia> listarTodas(Pageable pageable) { return repository.findAll(pageable); }

    @Transactional(readOnly = true)
    public Noticia buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Noticia nao encontrada."));
    }

    @Transactional
    public Noticia salvar(NoticiaRequest dados) {
        Noticia noticia = new Noticia();
        noticia.setTipo(1);noticia.setDestaque(0);
        aplicar(noticia, dados);
        validarEditoria(noticia.getTipo());
        validar(noticia);
        if (noticia.getSlug() == null || noticia.getSlug().isBlank() || (dados.contem("slug") && dados.getSlug()==null)) noticia.setSlug(gerarSlug(noticia.getTitulo()));
        verificarSlug(noticia);
        if(noticia.getComplemento().getEnderecoLegado().isBlank() || dados.contem("slug"))
            noticia.getComplemento().setEnderecoLegado(noticia.getSlug());
        return repository.save(noticia);
    }

    @Transactional
    public Noticia atualizar(Long id, NoticiaRequest dados) {
        Noticia noticia = buscarPorId(id);
        if(dados.contem("tipo")) validarEditoria(dados.getTipo());
        aplicar(noticia, dados);
        validar(noticia);
        if (noticia.getSlug() == null || noticia.getSlug().isBlank() || (dados.contem("slug") && dados.getSlug()==null)) noticia.setSlug(gerarSlug(noticia.getTitulo()));
        verificarSlug(noticia);
        if(noticia.getComplemento().getEnderecoLegado().isBlank() || dados.contem("slug"))
            noticia.getComplemento().setEnderecoLegado(noticia.getSlug());
        return repository.save(noticia);
    }

    private void aplicar(Noticia n, NoticiaRequest d) {
        if (d.contem("chapeu")) n.setChapeu(d.getChapeu());
        if (d.contem("titulo")) n.setTitulo(d.getTitulo());
        if (d.contem("subtitulo")) n.setSubtitulo(d.getSubtitulo());
        if (d.contem("texto")) n.setTexto(HtmlContent.clean(d.getTexto()));
        if (d.contem("imagemPrincipal")) n.setImagemPrincipal(d.getImagemPrincipal());
        if (d.contem("slug")) n.setSlug(d.getSlug());
        if (d.contem("metaTitle")) n.setMetaTitle(d.getMetaTitle());
        if (d.contem("metaDescription")) n.setMetaDescription(d.getMetaDescription());
        if (d.contem("keywords")) n.setKeywords(d.getKeywords());
        if (d.contem("data")) n.setData(d.getData());
        if (d.contem("tipo")) n.setTipo(d.getTipo());
        if (d.contem("destaque")) n.setDestaque(d.getDestaque());
        if (d.contem("fonteNoticia")) n.setFonteNoticia(d.getFonteNoticia());
        if (d.contem("idAutorNoticia")) n.setIdAutorNoticia(d.getIdAutorNoticia());
    }

    private void validarEditoria(Integer tipo) {
        if(tipo==null || !editorias.existsByIdAndAtivaTrue(tipo))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Selecione uma editoria ativa e cadastrada.");
    }
    private void validar(Noticia n) {
        if(n.getChapeu()==null) n.setChapeu("");
        if(n.getSubtitulo()==null) n.setSubtitulo("");
        if(n.getFonteNoticia()==null) n.setFonteNoticia("");
        if (n.getTitulo() == null || n.getTitulo().isBlank() || n.getTexto() == null
                || org.jsoup.Jsoup.parse(n.getTexto()).text().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Titulo e texto sao obrigatorios.");
        }
        String imagem = n.getImagemPrincipal();
        if (imagem != null && !imagem.isBlank() && !imagem.matches("(?i)(https?://[^\\s]+|/(?!/)[^\\s]*)")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Imagem deve ser uma URL HTTP(S) ou caminho iniciado por /.");
        }
    }

    private void verificarSlug(Noticia n) {
        if (n.getSlug().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe um slug valido.");
        if (repository.existsBySlugAndIdNot(n.getSlug(), n.getId() == null ? -1L : n.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Este slug ja esta em uso.");
        }
    }

    @Transactional
    public void excluir(Long id) { repository.delete(buscarPorId(id)); }

    private String gerarSlug(String titulo) {
        String normalizado = Normalizer.normalize(titulo, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        String slug = normalizado.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
        return slug.substring(0, Math.min(255, slug.length())).replaceAll("-$", "");
    }
}
