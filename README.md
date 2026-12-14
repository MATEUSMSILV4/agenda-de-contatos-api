# agenda-de-contatos-api

Agenda de Contatos API

API REST desenvolvida em Java com Spring Boot para gerenciamento de contatos. O projeto permite cadastrar, consultar, atualizar e excluir contatos, além de gerar relatórios nos formatos PDF e CSV.

O objetivo é desenvolver uma aplicação organizada em camadas, aplicando conceitos de desenvolvimento backend, persistência de dados e construção de APIs REST.

## Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java | Linguagem de programação |
| Spring Boot | Desenvolvimento da API REST |
| Spring Data JPA | Persistência e consultas ao banco de dados |
| Hibernate | Mapeamento objeto-relacional (ORM) |
| PostgreSQL | Banco de dados relacional |
| Maven | Gerenciamento de dependências e construção do projeto |
| OpenPDF | Geração de relatórios em PDF |
| Postman | Testes dos endpoints da API |

## Funcionalidades

### Gerenciamento de contatos

- Cadastro de novos contatos.
- Consulta de todos os contatos.
- Busca de contato por ID.
- Pesquisa de contatos pelo nome.
- Atualização de informações.
- Exclusão de contatos.
- Validação de campos obrigatórios.
- Verificação de e-mail duplicado no cadastro.

### Relatórios

A API disponibiliza a exportação dos contatos cadastrados em dois formatos:

**PDF**
- Relatório organizado em tabela.
- Identificação dos contatos.
- Nome, e-mail e telefones.
- Data de cadastro.

**CSV**
- Exportação dos contatos para planilhas.
- Compatibilidade com Excel.
- Dados separados por colunas.

## Endpoints da API

Base URL: `http://localhost:8081`

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/contatos` | Listar contatos |
| GET | `/contatos/{id}` | Buscar contato por ID |
| GET | `/contatos/buscar?name=Joao` | Pesquisar por nome |
| POST | `/contatos` | Cadastrar contato |
| PUT | `/contatos/{id}` | Atualizar contato |
| DELETE | `/contatos/{id}` | Excluir contato |
| GET | `/relatorios/contatos/pdf` | Gerar relatório PDF |
| GET | `/relatorios/contatos/csv` | Gerar relatório CSV |

## Exemplo de cadastro

Requisição:

`POST /contatos`

Corpo JSON:

```json
{
  "name": "João Silva",
  "email": "joao@email.com",
  "phone1": "81999999999",
  "phone2": "81988888888"
}
```

## Arquitetura do projeto

O projeto utiliza arquitetura em camadas, separando as responsabilidades:

```text
contact-manager
│
├── controller
│   ├── ContactController
│   └── RelatorioController
│
├── service
│   ├── ContactService
│   └── RelatorioService
│
├── repository
│   └── ContactRepository
│
├── model
│   └── Contact
│
├── exception
│
└── ...
```

**Responsabilidades:**

- Controller: recebe as requisições HTTP e retorna as respostas.
- Service: concentra as regras de negócio.
- Repository: realiza as operações de acesso ao banco de dados.
- Model: representa as entidades da aplicação.
- Exception: organiza o tratamento de exceções.

## Banco de dados

O projeto utiliza PostgreSQL para armazenar os contatos.

Configuração da conexão em `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/agenda
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD:1234}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Configure suas credenciais conforme o ambiente local.

## Como executar o projeto

1. Instale o Java e o PostgreSQL.
2. Crie o banco de dados `agenda`.
3. Configure a conexão no `application.properties`.
4. Abra o projeto em uma IDE compatível, como IntelliJ IDEA ou Eclipse.
5. Execute a aplicação Spring Boot.

A API estará disponível em:

`http://localhost:8081`

## Testes

Os endpoints podem ser testados utilizando o Postman.

Exemplos de testes:
- Cadastro de contatos.
- Consulta e pesquisa.
- Atualização e exclusão.
- Geração e download de relatórios PDF e CSV.

## Objetivo do projeto

Projeto pessoal desenvolvido com foco em aprendizado e construção de portfólio, colocando em prática conceitos de Java, Spring Boot, APIs REST, banco de dados relacional, arquitetura em camadas e geração de documentos.

**Status:** Em desenvolvimento.
