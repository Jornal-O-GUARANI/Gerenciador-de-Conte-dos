'use strict';
const $ = id => document.getElementById(id);
// Token apenas em memoria: recarregar a pagina exige novo login.
try { localStorage.removeItem('gerenciador2_jwt'); } catch { /* Armazenamento pode estar desativado. */ }
let token = null;
let role = 'READER';
let paginaAtual = 0;
let totalPaginas = 1;
let carregando = false;
let original = {};
const campos = ['chapeu', 'titulo', 'subtitulo', 'fonteNoticia', 'texto', 'imagemPrincipal', 'data', 'tipo', 'destaque'];

async function api(url, options = {}) {
    const headers = { ...options.headers };
    if (token) headers.Authorization = 'Bearer ' + token;
    if (options.body) headers['Content-Type'] = 'application/json';
    let res;
    try { res = await fetch(url, { ...options, headers }); }
    catch { throw new Error('Falha de conexao. Tente novamente.'); }
    const body = res.status === 204 ? null : await res.json().catch(() => null);
    if (!res.ok) {
        if (res.status === 401) sair();
        const camposErro = body?.campos ? Object.entries(body.campos).map(([k, v]) => `${k}: ${v}`).join('; ') : '';
        throw new Error(camposErro || body?.detail || 'Nao foi possivel concluir a operacao.');
    }
    return body;
}
function sair() {
    token = null; role = 'READER'; original = {};
    $('painelBox').classList.add('hidden'); $('formBox').classList.add('hidden');
    $('loginBox').classList.remove('hidden'); $('listaNoticias').replaceChildren();
    $('noticiaForm').reset(); $('senha').value = '';
    $('editoriasBox').classList.add('hidden'); $('listaEditorias').replaceChildren(); $('editoriaForm').reset();
}
$('sair').addEventListener('click', sair);
$('cancelar').addEventListener('click', () => $('formBox').classList.add('hidden'));
$('loginForm').addEventListener('submit', async e => {
    e.preventDefault(); $('loginErro').textContent = '';
    const button = e.submitter; button.disabled = true;
    try {
        const data = await api('/api/auth/login', { method:'POST', body:JSON.stringify({ login:$('login').value, senha:$('senha').value }) });
        token = data.token; $('senha').value = '';
        const me = await api('/api/auth/me'); role = me.role;
        if (!['ADMIN','EDITOR'].includes(role)) { sair(); throw new Error('Conta sem permissao editorial. Solicite acesso ao administrador.'); }
        $('sessao').textContent = `${me.login} — ${role === 'ADMIN' ? 'Administrador' : 'Editor'}`;
        paginaAtual = 0; await carregarEditorias();
        $('loginBox').classList.add('hidden'); $('painelBox').classList.remove('hidden');
        await carregarNoticias();
        $('editoriasBox').classList.toggle('hidden', role !== 'ADMIN');
    } catch (err) { $('loginErro').textContent = err.message; }
    finally { button.disabled = false; }
});
function botao(text, action, danger = false) {
    const el = document.createElement('button'); el.type = 'button'; el.textContent = text;
    if (danger) el.className = 'danger';
    el.addEventListener('click', action); return el;
}
async function carregarNoticias() {
    if (carregando) return;
    carregando = true; $('painelErro').textContent = '';
    $('btnAnt').disabled = true; $('btnProx').disabled = true;
    try {
        let data = await api(`/api/noticias?page=${paginaAtual}&size=20`);
        if (paginaAtual > 0 && paginaAtual >= data.totalPages) {
            paginaAtual = Math.max(0, data.totalPages - 1);
            data = await api(`/api/noticias?page=${paginaAtual}&size=20`);
        }
        totalPaginas = Math.max(1, data.totalPages);
        const nodes = data.content.map(n => {
            const row = document.createElement('div'); row.className = 'noticia';
            const info = document.createElement('div'); const title = document.createElement('strong');
            title.textContent = n.titulo || '(sem titulo)';
            const meta = document.createElement('small'); meta.textContent = `ID: ${n.id} | Data: ${n.data || '-'} | Fonte: ${n.fonteNoticia || '-'}`;
            info.append(title, document.createElement('br'), meta);
            const actions = document.createElement('div'); actions.className = 'acoes';
            actions.append(botao('Editar', () => editarNoticia(n.id)));
            if (role === 'ADMIN') actions.append(botao('Excluir', e => excluirNoticia(n.id, e.currentTarget), true));
            row.append(info, actions); return row;
        });
        $('listaNoticias').replaceChildren(...nodes);
        if (!nodes.length) $('listaNoticias').textContent = 'Nenhuma noticia cadastrada.';
        $('infoPagina').textContent = `Pagina ${paginaAtual + 1} de ${totalPaginas}`;
    } catch (err) { $('painelErro').textContent = err.message; }
    finally {
        carregando = false; $('btnAnt').disabled = paginaAtual <= 0;
        $('btnProx').disabled = paginaAtual + 1 >= totalPaginas;
    }
}
function abrirFormulario(n = {}) {
    original = {};
    $('noticiaForm').reset(); $('noticiaId').value = n.id || '';
    for (const campo of campos) {
        let valor = campo === 'data' && n.data ? n.data.slice(0, 19) : n[campo];
        if (campo === 'tipo') {
            valor = n.tipo ?? 1;
            // Uma editoria antiga/inativa pode ser preservada durante a edicao.
            if (n.id && !Array.from($('tipo').options).some(o => o.value === String(valor))) {
                const option = document.createElement('option'); option.value = valor;
                option.textContent = `Editoria ${valor} (legada ou inativa)`; option.disabled = true; $('tipo').append(option);
            }
        }
        if (campo === 'destaque') valor = n.destaque ?? 0;
        $(''+campo).value = valor ?? (campo === 'fonteNoticia' && !n.id ? 'Redacao' : '');
        original[campo] = $(''+campo).value;
    }
    $('formTitulo').textContent = n.id ? `Editar noticia #${n.id}` : 'Nova noticia';
    $('formErro').textContent = ''; $('formBox').classList.remove('hidden'); $('titulo').focus();
}
$('nova').addEventListener('click', () => abrirFormulario());
async function editarNoticia(id) {
    try { abrirFormulario(await api(`/api/noticias/${id}`)); }
    catch (err) { $('painelErro').textContent = err.message; }
}
$('noticiaForm').addEventListener('submit', async e => {
    e.preventDefault(); $('formErro').textContent = '';
    const button = e.submitter; button.disabled = true;
    try {
        const id = $('noticiaId').value; const payload = {};
        for (const campo of campos) {
            const value = $(''+campo).value;
            if (id && value === original[campo]) continue;
            if (!id && campo === 'data' && !value) continue;
            payload[campo] = ['tipo','destaque'].includes(campo) ? Number(value) : (value === '' && !['titulo','texto'].includes(campo) ? null : value);
        }
        if (Object.keys(payload).length) await api(id ? `/api/noticias/${id}` : '/api/noticias', {
            method:id ? 'PATCH' : 'POST', body:JSON.stringify(payload)
        });
        $('formBox').classList.add('hidden'); await carregarNoticias();
    } catch (err) { $('formErro').textContent = err.message; }
    finally { button.disabled = false; }
});
async function excluirNoticia(id, button) {
    if (!confirm(`Excluir a noticia #${id}?`)) return;
    button.disabled = true;
    try { await api(`/api/noticias/${id}`, { method:'DELETE' }); await carregarNoticias(); }
    catch (err) { $('painelErro').textContent = err.message; }
    finally { button.disabled = false; }
}
$('btnAnt').addEventListener('click', () => { if (!carregando && paginaAtual > 0) { paginaAtual--; carregarNoticias(); } });
$('btnProx').addEventListener('click', () => { if (!carregando && paginaAtual + 1 < totalPaginas) { paginaAtual++; carregarNoticias(); } });

let editorias = [];
async function carregarEditorias() {
    const lista = []; let numero = 0; let data;
    do {
        data = await api(`/api/editorias?incluirInativas=true&page=${numero++}&size=100&sort=nome,asc`);
        lista.push(...data.content);
    } while (!data.last);
    editorias = lista;
    const anterior = $('tipo').value;
    const vazio = document.createElement('option'); vazio.value = ''; vazio.textContent = 'Selecione uma editoria';
    $('tipo').replaceChildren(vazio, ...lista.filter(e => e.ativa).map(e => {
        const option = document.createElement('option'); option.value = e.id; option.textContent = e.nome; return option;
    }));
    if (anterior && $('noticiaId').value && !Array.from($('tipo').options).some(o => o.value === anterior)) {
        const option = document.createElement('option'); option.value = anterior; option.disabled = true;
        option.textContent = `${lista.find(e => String(e.id) === anterior)?.nome || 'Editoria ' + anterior} (inativa)`;
        $('tipo').append(option);
    }
    $('tipo').value = anterior;
    if (role !== 'ADMIN') return;
    $('listaEditorias').replaceChildren(...lista.map(e => {
        const row = document.createElement('div'); row.className = 'noticia';
        const nome = document.createElement('span'); nome.textContent = `${e.id} — ${e.nome}${e.ativa ? '' : ' (inativa)'}`;
        const acoes = document.createElement('div'); acoes.className = 'acoes';
        acoes.append(botao('Editar editoria', () => {
            $('editoriaId').value = e.id; $('editoriaNome').value = e.nome; $('editoriaSlug').value = e.slug;
            $('editoriaDescricao').value = e.descricao || ''; $('editoriaAtiva').checked = e.ativa; $('editoriaNome').focus();
        }));
        if (e.ativa) acoes.append(botao('Desativar', async () => {
            if (!confirm(`Desativar a editoria ${e.nome}? As noticias existentes serao preservadas.`)) return;
            try { await api(`/api/editorias/${e.id}`, {method:'DELETE'}); await carregarEditorias(); }
            catch (err) { $('editoriaErro').textContent = err.message; }
        },true));
        row.append(nome,acoes); return row;
    }));
}
$('editoriaCancelar').addEventListener('click', () => { $('editoriaForm').reset(); $('editoriaId').value = ''; $('editoriaErro').textContent = ''; });
$('editoriaForm').addEventListener('submit', async e => {
    e.preventDefault(); const button = e.submitter; button.disabled = true; $('editoriaErro').textContent = '';
    try {
        const id = $('editoriaId').value;
        await api(id ? `/api/editorias/${id}` : '/api/editorias', {method:id ? 'PUT' : 'POST',body:JSON.stringify({
            nome:$('editoriaNome').value.trim(),slug:$('editoriaSlug').value.trim() || null,
            descricao:$('editoriaDescricao').value || null,ativa:$('editoriaAtiva').checked
        })});
        $('editoriaForm').reset(); $('editoriaId').value = ''; await carregarEditorias();
    } catch (err) { $('editoriaErro').textContent = err.message; }
    finally { button.disabled = false; }
});
