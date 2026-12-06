# Sistema Automotivo - Gestão de Estoque de Veículos

API REST desenvolvida em Java com Spring Boot e MySQL para gerenciamento de estoque de veículos.

O sistema permite cadastrar marcas, modelos e veículos, consultar informações, aplicar filtros, atualizar dados e remover veículos do estoque.

## Tecnologias utilizadas

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- MySQL 9.7
- Maven
- Git e GitHub

## Funcionalidades

### Marcas
- Cadastrar marcas.
- Listar marcas cadastradas.

### Modelos
- Cadastrar modelos associados a uma marca.
- Listar modelos cadastrados.

### Veículos
- Cadastrar veículos.
- Listar veículos.
- Consultar veículos por ano.
- Consultar veículos por disponibilidade.
- Consultar veículos por modelo.
- Consultar veículos por marca.
- Filtrar veículos por preço máximo.
- Atualizar preço, quilometragem e disponibilidade.
- Excluir veículos do estoque.

## Estrutura do projeto

```text
src
├── main
│   ├── java
│   │   └── com.sistemaautomotivo
│   │       ├── controller
│   │       ├── model
│   │       ├── repository
│   │       ├── service
│   │       └── SistemaAutomotivoApplication.java
│   └── resources
│       ├── application.properties
│       └── application.properties.example
└── test
    └── java
```

### Organização das camadas

- **Controller:** recebe e responde às requisições HTTP.
- **Model:** representa as entidades do sistema.
- **Repository:** realiza a comunicação com o banco de dados.
- **Service:** concentra as regras e operações do sistema.

## Banco de dados

O projeto utiliza MySQL para armazenar as informações.

O banco de dados deve ser criado antes de executar a aplicação:

```sql
CREATE DATABASE sistema_automotivo;
```

As tabelas são gerenciadas pelo Hibernate por meio do Spring Data JPA.

Relacionamentos:
- Uma marca pode possuir vários modelos.
- Um modelo pertence a uma marca.
- Um modelo pode estar associado a vários veículos.
- Um veículo está associado a um modelo.

## Como executar o projeto

### 1. Pré-requisitos

- Java JDK 21 ou superior.
- MySQL instalado e em execução.
- Git.

### 2. Clonar o repositório

```bash
git clone https://github.com/ysabelle-a/sistema-automotivo.git
```

Entre na pasta do projeto:

```bash
cd sistema-automotivo
```

### 3. Configurar o banco de dados

Crie o banco `sistema_automotivo` no MySQL.

Na pasta `src/main/resources`, utilize o arquivo `application.properties.example` como referência e crie seu próprio arquivo `application.properties`.

Configure as credenciais por meio das variáveis de ambiente:

- `DB_USERNAME`: usuário do MySQL.
- `DB_PASSWORD`: senha do MySQL.

**Importante:** não compartilhe suas credenciais nem publique o arquivo `application.properties` no GitHub.

### 4. Executar a aplicação

No Windows PowerShell, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

A aplicação será iniciada na porta:

```text
http://localhost:8080
```

## Endpoints da API

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/marcas` | Cadastrar marca |
| GET | `/marcas` | Listar marcas |
| POST | `/modelos` | Cadastrar modelo |
| GET | `/modelos` | Listar modelos |
| POST | `/veiculos` | Cadastrar veículo |
| GET | `/veiculos` | Listar veículos |
| PUT | `/veiculos/{id}` | Atualizar veículo |
| DELETE | `/veiculos/{id}` | Excluir veículo |
| GET | `/veiculos/ano/{ano}` | Filtrar por ano |
| GET | `/veiculos/disponibilidade/{disponivel}` | Filtrar por disponibilidade |
| GET | `/veiculos/modelo/{modeloId}` | Filtrar por modelo |
| GET | `/veiculos/marca/{marcaId}` | Filtrar por marca |
| GET | `/veiculos/preco-maximo?preco={valor}` | Filtrar por preço máximo |

## Exemplos de requisições

As requisições abaixo podem ser realizadas por ferramentas como Postman ou PowerShell.

### Cadastrar uma marca

`POST /marcas`

```json
{
  "nome": "Toyota"
}
```

### Cadastrar um modelo

`POST /modelos`

```json
{
  "nome": "Corolla",
  "marca": {
    "id": 1
  }
}
```

### Cadastrar um veículo

`POST /veiculos`

```json
{
  "ano": 2022,
  "cor": "Prata",
  "preco": 95000.00,
  "quilometragem": 35000,
  "disponivel": true,
  "modelo": {
    "id": 1
  }
}
```

### Atualizar um veículo

`PUT /veiculos/1`

```json
{
  "preco": 92000.00,
  "quilometragem": 40000,
  "disponivel": true
}
```

## Testes

Os endpoints foram testados manualmente utilizando requisições HTTP via PowerShell, verificando operações de cadastro, consulta, filtragem, atualização e exclusão.

## Autora

Desenvolvido por **Ysabelle Almeida** como projeto acadêmico, utilizando Java, Spring Boot e MySQL.

## Repositório

[GitHub — sistema-automotivo](https://github.com/ysabelle-a/sistema-automotivo)
