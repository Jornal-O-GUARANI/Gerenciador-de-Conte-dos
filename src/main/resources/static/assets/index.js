'use strict';
const $ = id => document.getElementById(id);
let paginaAtual = 0;
let totalPaginas = 1;
let carregando = false;
function texto(tag, classe, value) {
    const node = document.createElement(tag); node.className = classe; node.textContent = value; return node;
}
async function carregarFeed() {
    if (carregando) return;
    carregando = true; $('btnAnt').disabled = true; $('btnProx').disabled = true;
    try {
        const res = await fetch(`/api/noticias?page=${paginaAtual}&size=10`);
        if (!res.ok) throw new Error();
        const data = await res.json(); totalPaginas = Math.max(1, data.totalPages);
        const nodes = data.content.map(n => {
            const article = document.createElement('article'); article.className = 'card';
            if (n.chapeu) article.append(texto('div','chapeu',n.chapeu));
            article.append(texto('h2','titulo',n.titulo || '(sem titulo)'));
            if (n.subtitulo) article.append(texto('p','subtitulo',n.subtitulo));
            article.append(texto('div','meta', `Por ${n.fonteNoticia || 'Redacao'} • ${n.data ? n.data.replace('T',' ').substring(0,16) : ''}`));
            // Somente o corpo editorial, sanitizado pelo backend, aceita HTML.
            const body = document.createElement('div'); body.className = 'texto hidden';
            body.id = `texto-${n.id}`; body.innerHTML = n.texto || '';
            const button = texto('button','', 'Ler noticia'); button.type = 'button';
            button.setAttribute('aria-expanded','false'); button.setAttribute('aria-controls',body.id);
            button.addEventListener('click', () => {
                const hidden = body.classList.toggle('hidden');
                button.setAttribute('aria-expanded', String(!hidden)); button.textContent = hidden ? 'Ler noticia' : 'Recolher noticia';
            });
            if (n.imagemPrincipal) {
                const url = new URL(n.imagemPrincipal, location.origin);
                if (['http:', 'https:'].includes(url.protocol)) {
                    const img = document.createElement('img'); img.src = url.href; img.alt = n.titulo || ''; img.loading = 'lazy'; article.append(img);
                }
            }
            article.append(button,body); return article;
        });
        $('feed').replaceChildren(...nodes);
        if (!nodes.length) $('feed').textContent = 'Nenhuma noticia publicada.';
        $('infoPagina').textContent = `Pagina ${paginaAtual + 1} de ${totalPaginas}`;
    } catch { $('feed').textContent = 'Nao foi possivel carregar as noticias. Tente novamente.'; }
    finally { carregando = false; $('btnAnt').disabled = paginaAtual <= 0; $('btnProx').disabled = paginaAtual + 1 >= totalPaginas; }
}
$('btnAnt').addEventListener('click', () => { if (!carregando && paginaAtual > 0) { paginaAtual--; carregarFeed(); } });
$('btnProx').addEventListener('click', () => { if (!carregando && paginaAtual + 1 < totalPaginas) { paginaAtual++; carregarFeed(); } });
carregarFeed();
