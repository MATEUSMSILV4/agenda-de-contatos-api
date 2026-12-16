# 📒 Agenda de Contatos

Aplicação em **Java + Spring Boot** para gerenciamento de contatos, com **API REST**, **interface web (Thymeleaf + Bootstrap)**, **favoritos** e **relatórios filtráveis em PDF e CSV**.

![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)
![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-banco-blue)

---

## 📑 Sumário

1. [Visão geral](#-visão-geral)
2. [Telas do sistema](#-telas-do-sistema)
3. [Funcionalidades](#-funcionalidades)
4. [Tecnologias](#-tecnologias)
5. [Arquitetura](#-arquitetura)
6. [Modelo de dados](#-modelo-de-dados)
7. [Endpoints da API](#-endpoints-da-api)
8. [Rotas da interface web](#-rotas-da-interface-web)
9. [Como executar](#-como-executar)
10. [Histórico de alterações](#-histórico-de-alterações)
11. [Testes da API](#-testes-da-api)
12. [Próximos passos](#-próximos-passos)
13. [Autor](#-autor)

---

## 🎯 Visão geral

Projeto pessoal criado para praticar e demonstrar conceitos de desenvolvimento back-end:

- API RESTful organizada em camadas (controller, service, repository, model);
- persistência com Spring Data JPA / Hibernate em PostgreSQL;
- validação de dados e tratamento centralizado de exceções;
- consultas dinâmicas com **JPA Specification**;
- geração de documentos (PDF e CSV);
- interface web server-side com Thymeleaf, sem alterar a API REST.

---

## 🖼️ Telas do sistema

> 📸 **Como adicionar seus prints:** salve as imagens na pasta `docs/images/` com **os mesmos nomes** abaixo (ou ajuste os caminhos). Os arquivos que acompanham este README são apenas marcadores — basta substituí-los.

### Interface web

| Lista de contatos | Busca e filtro de favoritos |
|:---:|:---:|
| ![Lista de contatos](docs/images/01-lista-contatos.png) | ![Busca e favoritos](docs/images/02-busca-favoritos.png) |
| *Lista com total de contatos e estrela de favorito* | *Pesquisa por nome e filtro "somente favoritos"* |

| Cadastro de contato | Validação de formulário |
|:---:|:---:|
| ![Cadastro](docs/images/03-cadastro.png) | ![Validação](docs/images/04-validacao.png) |
| *Formulário de novo contato* | *Mensagens de erro (campo obrigatório / e-mail duplicado)* |

| Edição de contato | Tela de relatórios |
|:---:|:---:|
| ![Edição](docs/images/05-edicao.png) | ![Relatórios](docs/images/06-relatorios.png) |
| *Formulário preenchido para edição* | *Filtros por período, favoritos e formato* |

### Relatórios gerados

| Relatório em PDF | Relatório em CSV (Excel) |
|:---:|:---:|
| ![PDF](docs/images/07-relatorio-pdf.png) | ![CSV](docs/images/08-relatorio-csv.png) |
| *Tabela de contatos exportada em PDF* | *Arquivo CSV aberto no Excel (acentos corretos)* |

### API e banco de dados

| Documentação Swagger | Teste no Postman |
|:---:|:---:|
| ![Swagger](docs/images/09-swagger.png) | ![Postman](docs/images/10-postman.png) |
| *Endpoints documentados (OpenAPI)* | *Exemplo de requisição `POST /contatos`* |

| Tabela `contato` no PostgreSQL |
|:---:|
| ![Banco de dados](docs/images/11-banco-de-dados.png) |
| *Estrutura e registros no pgAdmin/DBeaver* |

---

## ✅ Funcionalidades

### Contatos
- Cadastrar, listar, buscar por ID, pesquisar por nome, atualizar e excluir.
- Validação de campos obrigatórios (nome e telefone principal) e de formato de e-mail.
- Bloqueio de e-mail duplicado no cadastro.
- Registro automático de **data de criação** e **data da última edição**.

### Favoritos ⭐
- Marcar e desmarcar contatos como favoritos.
- Listar apenas os favoritos (API e interface web).

### Relatórios 📄
- Exportação em **PDF** (tabela) e **CSV** (compatível com Excel, com BOM UTF-8 e separador `;`).
- Filtros: **data inicial**, **data final** e **somente favoritos**.
- Mesma busca reaproveitada pela tela, pelo PDF e pelo CSV.

### Interface web 🖥️
- Telas em português com Bootstrap 5 e Bootstrap Icons.
- Mensagens de sucesso e erro após cada ação.
- Layout reutilizável com fragmentos Thymeleaf (`head` e `navbar`).

---

## 🛠️ Tecnologias

| Tecnologia | Finalidade |
|---|---|
| Java 17 | Linguagem |
| Spring Boot | Base da aplicação (Web MVC, validação, devtools) |
| Spring Data JPA + Hibernate | Persistência e ORM |
| PostgreSQL | Banco de dados relacional |
| Thymeleaf | Templates da interface web |
| Bootstrap 5 + Bootstrap Icons | Estilo da interface (via CDN) |
| OpenCSV | Dependência para exportação CSV |
| OpenPDF | Geração de relatórios em PDF |
| springdoc-openapi | Documentação Swagger / OpenAPI |
| dotenv-java | Leitura das credenciais do arquivo `.env` |
| Maven (wrapper) | Build e dependências |
| Postman | Testes manuais dos endpoints |

---

## 🧱 Arquitetura

```text
contact-manager/
└── src/main/
    ├── java/br/com/agenda/contact_manager/
    │   ├── ContactManagerApplication.java   # Inicialização + leitura do .env
    │   ├── controller/
    │   │   ├── ContactController.java       # API REST de contatos e favoritos
    │   │   ├── RelatorioController.java     # API REST de relatórios (json/csv/pdf)
    │   │   └── ContactViewController.java   # Rotas da interface web (/web/...)
    │   ├── service/
    │   │   ├── ContactService.java          # Regras de negócio
    │   │   └── RelatorioService.java        # Geração de CSV e PDF
    │   ├── repository/
    │   │   └── ContactRepository.java       # Acesso a dados (JPA + Specification)
    │   ├── specification/
    │   │   └── RelatorioSpecification.java  # Filtros dinâmicos dos relatórios
    │   ├── DTO/
    │   │   └── RelatorioFiltro.java         # Record com os filtros
    │   ├── model/
    │   │   └── Contact.java                 # Entidade
    │   └── exception/
    │       ├── ContactNotFoundException.java
    │       └── GlobalExceptionHandler.java  # @RestControllerAdvice
    └── resources/
        ├── application.properties
        └── templates/
            ├── fragments/layout.html        # head e navbar reutilizáveis
            ├── contatos/lista.html
            ├── contatos/form.html
            └── relatorios.html
```

**Responsabilidades**

- **Controller** – recebe as requisições e devolve a resposta (JSON, arquivo ou página HTML).
- **Service** – concentra as regras de negócio e a geração de relatórios.
- **Repository** – acesso ao banco, incluindo consultas derivadas e `Specification`.
- **Specification** – monta o `WHERE` dinâmico conforme os filtros informados.
- **Exception** – tratamento centralizado de erros.

---

## 🗄️ Modelo de dados

Tabela **`contato`** (criada/atualizada automaticamente pelo Hibernate):

| Coluna | Tipo | Obrigatório | Observação |
|---|---|:---:|---|
| `id` | bigint | ✔ | Chave primária (identity) |
| `nome` | varchar | ✔ | `@NotBlank` |
| `telefone1` | varchar | ✔ | Telefone principal, `@NotBlank` |
| `telefone2` | varchar | ✖ | Telefone secundário |
| `email` | varchar | ✖ | `@Email`; não pode repetir no cadastro |
| `favorito` | boolean | ✔ | Padrão `false` |
| `criado_em` | timestamp | ✔ | Preenchido automaticamente (`@PrePersist`) |
| `editado_em` | timestamp | ✖ | Atualizado a cada edição |

---

## 🔌 Endpoints da API

Base URL: `http://localhost:8081`

### Contatos

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/contatos` | Listar todos os contatos |
| `GET` | `/contatos/{id}` | Buscar por ID |
| `GET` | `/contatos/buscar?name=Joao` | Pesquisar por nome |
| `POST` | `/contatos` | Cadastrar contato |
| `PUT` | `/contatos/{id}` | Atualizar contato |
| `DELETE` | `/contatos/{id}` | Excluir contato |

### Favoritos

| Método | Endpoint | Descrição |
|---|---|---|
| `PUT` | `/contatos/{id}/favorito` | Marcar como favorito |
| `DELETE` | `/contatos/{id}/favorito` | Remover dos favoritos |
| `GET` | `/contatos/favoritos` | Listar favoritos |

### Relatórios

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/relatorios/contatos` | Retorna JSON (padrão) |
| `GET` | `/relatorios/contatos?formato=pdf` | Baixa o PDF |
| `GET` | `/relatorios/contatos?formato=csv` | Baixa o CSV |

Filtros opcionais (combináveis): `dataInicio=AAAA-MM-DD`, `dataFim=AAAA-MM-DD`, `favoritados=true|false`.

Exemplo:

```http
GET /relatorios/contatos?formato=pdf&dataInicio=2026-01-01&dataFim=2026-12-31&favoritados=true
```

### Exemplo de cadastro

`POST /contatos`

```json
{
  "name": "João Silva",
  "email": "joao@email.com",
  "phone1": "81999999999",
  "phone2": "81988888888"
}
```

📘 Documentação interativa (Swagger): `http://localhost:8081/swagger-ui.html`

---

## 🌐 Rotas da interface web

| Rota | Descrição |
|---|---|
| `/` | Redireciona para a lista de contatos |
| `/web/contatos` | Lista, busca por nome (`?q=`) e filtro de favoritos (`?favoritos=true`) |
| `/web/contatos/novo` | Formulário de cadastro |
| `/web/contatos/{id}/editar` | Formulário de edição |
| `/web/contatos/{id}/excluir` | Exclusão (POST) |
| `/web/contatos/{id}/favorito` | Favoritar / desfavoritar (POST) |
| `/web/relatorios` | Tela para gerar relatórios PDF/CSV com filtros |

---

## 🚀 Como executar

### Pré-requisitos

- Java 17
- PostgreSQL
- (Opcional) Postman

### Passo a passo

1. **Clone o repositório**

   ```bash
   git clone https://github.com/MATEUSMSILV4/agenda-de-contatos-api.git
   cd agenda-de-contatos-api/contact-manager
   ```

2. **Crie o banco de dados**

   ```sql
   CREATE DATABASE agenda;
   ```

3. **Crie o arquivo `.env`** na pasta `contact-manager` (ele já está no `.gitignore`):

   ```env
   DB_URL=jdbc:postgresql://localhost:5432/agenda
   DB_USERNAME=seu_usuario
   DB_PASSWORD=sua_senha
   ```

4. **Execute a aplicação**

   ```bash
   ./mvnw spring-boot:run        # Linux/macOS
   mvnw.cmd spring-boot:run      # Windows
   ```

   Ou rode a classe `ContactManagerApplication` pela IDE (IntelliJ / Eclipse).

5. **Acesse**

   | O quê | URL |
   |---|---|
   | Interface web | http://localhost:8081 |
   | API REST | http://localhost:8081/contatos |
   | Swagger | http://localhost:8081/swagger-ui.html |

> 💡 Se a porta 8081 estiver ocupada, altere `server.port` em `application.properties`.

---

## 🔄 Histórico de alterações

Resumo da evolução do projeto, da primeira versão até o estado atual.

### 1️⃣ Recriação do projeto com Spring Boot
- Projeto refeito do zero com **Spring Boot** e **Java 17**, em arquitetura em camadas.
- Migração do Eclipse para o **IntelliJ IDEA**.
- Persistência com **PostgreSQL** (`ddl-auto=update`) e entidade `Contact` mapeada para a tabela `contato`.

### 2️⃣ CRUD de contatos e validações
- Endpoints de cadastro, listagem, busca por ID e por nome, atualização e exclusão.
- Validações com Bean Validation (`@NotBlank`, `@Email`).
- Verificação de **e-mail duplicado** no cadastro.
- Exceção própria (`ContactNotFoundException`) e `GlobalExceptionHandler`.
- Campos de auditoria: `criadoEm` (automático) e `editadoEm`.

### 3️⃣ Segurança das credenciais com `.env`
- Credenciais do banco removidas do código e movidas para o arquivo `.env`.
- Leitura com `dotenv-java` na classe principal e `spring.config.import` no `application.properties`.
- `.env` incluído no `.gitignore`.

### 4️⃣ Relatórios em PDF e CSV
- Exportação com **OpenPDF** (PDF) e CSV com BOM UTF-8 e separador `;` para abrir corretamente no Excel.
- Escape de valores no CSV (`;`, aspas e quebras de linha).
- Dependências `opencsv` e `openpdf` adicionadas ao `pom.xml`.

### 5️⃣ Filtros nos relatórios
- Criação do record `RelatorioFiltro` e da `RelatorioSpecification`.
- Filtros por **período** e por **favoritos**, aplicados de forma dinâmica.
- Endpoint único `/relatorios/contatos` com parâmetro `formato` (`json`, `csv` ou `pdf`).

### 6️⃣ Contatos favoritos ⭐
- Novo campo `favorito` na entidade.
- Endpoints para favoritar, desfavoritar e listar favoritos.
- Coluna "Favorito" incluída nos relatórios PDF e CSV.

### 7️⃣ Interface web com Thymeleaf 🖥️
- `ContactViewController` sob `/web/...`, sem alterar a API REST, entidades ou services.
- Telas de lista, formulário e relatórios, com Bootstrap 5 e textos em português.
- Fragmentos reutilizáveis (`layout.html`), mensagens de sucesso/erro e proteção para que o formulário não altere `id` nem `favorito`.

### 8️⃣ Documentação da API
- Integração com **springdoc-openapi** (Swagger UI).

> 📝 *Dica: adicione aqui as datas de cada etapa ou os links dos commits/pull requests correspondentes.*

---

## 🧪 Testes da API

Os endpoints podem ser testados com o **Postman** ou pelo **Swagger UI**.

Roteiro sugerido:

- [ ] Cadastrar contato válido
- [ ] Tentar cadastrar com e-mail duplicado
- [ ] Tentar cadastrar sem nome / sem telefone
- [ ] Listar e pesquisar por nome
- [ ] Atualizar e excluir
- [ ] Favoritar, desfavoritar e listar favoritos
- [ ] Baixar relatório PDF e CSV com e sem filtros

---

## 🔭 Próximos passos

- [ ] Tratar erros de validação com respostas JSON padronizadas (400 / 409) em vez de reutilizar `ContactNotFoundException`
- [ ] Impedir e-mail duplicado também na **atualização**
- [ ] Aplicar `@Valid` no `PUT /contatos/{id}`
- [ ] Usar DTOs de entrada/saída em vez de expor a entidade
- [ ] Paginação na listagem
- [ ] Testes automatizados (unitários e de integração)
- [ ] Migrações com Flyway no lugar de `ddl-auto=update`
- [ ] Autenticação com Spring Security
- [ ] Deploy (Docker / nuvem)

---

## 👨‍💻 Autor

**Mateus Marcolino da Silva** — Desenvolvedor Java back-end

- GitHub: [@MATEUSMSILV4](https://github.com/MATEUSMSILV4)
