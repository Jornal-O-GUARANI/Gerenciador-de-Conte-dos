# Gerenciador de Conteúdos Java

Aplicação Java com Spring Boot, API REST, feed público e painel administrativo. A instalação começa sem notícias, editorias, autores ou contas predefinidas. O usuário cadastra seus próprios dados.

## Requisitos

- JDK 17 ou superior.
- Maven 3.6.3 ou superior.
- MySQL 8 ou superior.

## 1. Obter o projeto

```sh
git clone https://github.com/Jornal-O-GUARANI/Gerenciador-de-Conte-dos.git
cd Gerenciador-de-Conte-dos
```

## 2. Criar um banco vazio

No MySQL, crie um banco exclusivo para esta instalação:

```sql
CREATE DATABASE gerenciador CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Configure um usuário MySQL com acesso a esse banco e permissão para criar e atualizar tabelas. A aplicação cria a estrutura ao iniciar, sem preencher cadastros. Os registros são preservados nas próximas inicializações.

## 3. Configurar o ambiente

Exemplo em PowerShell. Substitua os valores indicados pelos seus:

```powershell
$env:DB_URL = 'jdbc:mysql://localhost:3306/gerenciador?serverTimezone=America/Sao_Paulo'
$env:DB_USERNAME = 'SEU_USUARIO_MYSQL'
$env:DB_PASSWORD = 'SUA_SENHA_MYSQL'
$env:ADMIN_LOGINS = 'SEU_LOGIN'
$env:INITIAL_ADMIN_NAME = 'SEU_NOME'
$env:INITIAL_ADMIN_LOGIN = 'SEU_LOGIN'
$senha = Read-Host 'Crie sua senha (minimo 12 caracteres, maximo 72 bytes)' -AsSecureString
$env:INITIAL_ADMIN_PASSWORD = [System.Net.NetworkCredential]::new('', $senha).Password
$gerador = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$bytes = New-Object byte[] 48
$gerador.GetBytes($bytes)
$gerador.Dispose()
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
```

Guarde `JWT_SECRET` em local seguro e reutilize o mesmo valor nos próximos inícios. A senha da conta é armazenada com BCrypt. Nenhuma credencial deve ser adicionada ao Git.

O arquivo `.env.example` é apenas uma referência: Spring Boot não carrega arquivos `.env` automaticamente. No Linux/macOS, defina as mesmas variáveis com `export`.

| Variável | Uso |
| --- | --- |
| `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` | Conexão com seu banco |
| `JWT_SECRET` | Chave aleatória com pelo menos 32 bytes |
| `ADMIN_LOGINS` | Logins administrativos separados por vírgula |
| `EDITOR_LOGINS` | Logins de editores separados por vírgula; opcional |
| `INITIAL_ADMIN_NAME`, `INITIAL_ADMIN_LOGIN`, `INITIAL_ADMIN_PASSWORD` | Dados fornecidos por você para cadastrar a primeira conta |
| `JWT_EXPIRATION_MS` | Validade do token; padrão: `3600000` (uma hora) |
| `SERVER_PORT` | Porta HTTP; padrão: `8080` |

## 4. Cadastrar a primeira conta e executar

```powershell
mvn clean package
java -jar target/gerenciador-0.0.1-SNAPSHOT.jar --app.create-admin=true
```

Esse comando cadastra somente a conta que você informou. Ele funciona apenas quando não há usuários cadastrados e exige que o login esteja em `ADMIN_LOGINS`. Não cria editorias ou conteúdos.

Abra [o painel](http://localhost:8080/admin.html) e entre com seu login e senha. O [feed público](http://localhost:8080/) começa vazio.

Encerre com `Ctrl+C`. Remova os dados temporários do cadastro da sessão:

```powershell
Remove-Item Env:INITIAL_ADMIN_NAME, Env:INITIAL_ADMIN_LOGIN, Env:INITIAL_ADMIN_PASSWORD
```

Nas próximas execuções, configure as variáveis de conexão, permissões e JWT e inicie sem a opção de cadastro:

```powershell
java -jar target/gerenciador-0.0.1-SNAPSHOT.jar
```

Também é possível executar com `mvn spring-boot:run` após o primeiro cadastro.

## 5. Cadastrar seus conteúdos

No painel, cadastre suas editorias primeiro. Depois, crie notícias escolhendo uma editoria ativa. Notícias e editorias possuem telas no painel. Autores, articulistas, artigos, impressos e vídeos possuem APIs; nem todos possuem telas próprias nesta versão.

Administradores podem criar, editar e excluir conteúdos. Editores podem consultar, criar e editar, sem excluir notícias. Login fora das listas não recebe acesso editorial. Reinicie após alterar as listas de permissões. O token fica apenas na memória do navegador; atualizar a página exige entrar novamente.

As integrações externas de e-mail, IA e publicação são contratos de código e não estão conectadas nesta versão.

## Estrutura

- `src/main/java`: API, regras de negócio, persistência e segurança.
- `src/main/resources/static`: painel, feed, CSS e JavaScript.
- `src/main/resources/application.properties`: configuração por variáveis de ambiente.
- `pom.xml`: dependências e build Maven.

## Problemas frequentes

- **Variável ausente:** defina as variáveis na mesma sessão do terminal que inicia o Java.
- **Falha de conexão:** verifique se o MySQL está ativo, se o banco existe e se o usuário tem as permissões necessárias.
- **Primeira conta já cadastrada:** execute sem `--app.create-admin=true`.
- **403 no painel:** confira se seu login está em `ADMIN_LOGINS` ou `EDITOR_LOGINS` e reinicie.
- **Nenhuma editoria disponível:** cadastre uma editoria ativa antes de criar uma notícia.
- **Porta ocupada:** configure `SERVER_PORT` com uma porta livre.
