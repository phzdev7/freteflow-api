# 🚚 FreteFlow API

**Transportation Management REST API**

API REST desenvolvida em Java e Spring Boot com o objetivo de gerenciar operações logísticas, incluindo o cadastro e gerenciamento de veículos.

O FreteFlow é um projeto de aprendizado e portfólio, desenvolvido com foco em programação Back-end, arquitetura em camadas, persistência de dados e desenvolvimento de APIs REST.

## 🎯 Objetivo

Desenvolver uma API capaz de centralizar operações logísticas, permitindo o gerenciamento de informações por meio de endpoints REST e integração com banco de dados MySQL.

## 🛠️ Tecnologias utilizadas

- Java 25
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven

## 🏗️ Arquitetura do projeto

O projeto utiliza arquitetura em camadas para organizar as responsabilidades:

- **Controller:** recebe e responde às requisições HTTP.
- **Service:** concentra a lógica de negócio.
- **Repository:** realiza a comunicação com o banco de dados.
- **Model:** representa as entidades persistidas no banco.

## 🚀 Funcionalidades

### Gerenciamento de veículos (CRUD)

- [x] Cadastrar veículos
- [x] Listar todos os veículos
- [x] Buscar veículo por ID
- [x] Atualizar dados de veículos
- [x] Excluir veículos

## 🔗 Endpoints da API

Base URL: `http://localhost:8080`

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/veiculos` | Cadastrar veículo |
| GET | `/api/veiculos` | Listar todos os veículos |
| GET | `/api/veiculos/{id}` | Buscar veículo por ID |
| PUT | `/api/veiculos/{id}` | Atualizar veículo |
| DELETE | `/api/veiculos/{id}` | Excluir veículo |

### 📌 Exemplo de cadastro (POST)

Endpoint: `/api/veiculos`

```json
{
  "modelo": "Volvo FH",
  "placa": "ABC1D23",
  "capacidadeCarga": 18.5,
  "ano": 2022,
  "disponivel": true
}
```

### 📌 Exemplo de atualização (PUT)

Endpoint: `/api/veiculos/1`

```json
{
  "modelo": "Mercedes-Benz Actros",
  "placa": "ABC1D23",
  "capacidadeCarga": 20.0,
  "ano": 2024,
  "disponivel": false
}
```

### 📌 Exemplo de busca por ID (GET)

Endpoint: `/api/veiculos/1`

Retorna os dados do veículo correspondente ao ID informado.

### 📌 Exemplo de listagem (GET)

Endpoint: `/api/veiculos`

Retorna a lista de veículos cadastrados.

### 📌 Exemplo de exclusão (DELETE)

Endpoint: `/api/veiculos/1`

Remove o veículo correspondente ao ID informado.

## ⚙️ Configuração e execução

1. Clone o repositório:

```bash
git clone https://github.com/phzdev7/freteflow-api.git
```

2. Acesse a pasta do projeto:

```bash
cd freteflow-api
```

3. Configure o banco de dados MySQL e a variável de ambiente `DB_PASSWORD` conforme o seu ambiente.

4. Execute a aplicação pelo Eclipse ou utilizando Maven:

```bash
mvn spring-boot:run
```

A API ficará disponível em:

`http://localhost:8080`

## 📌 Status do projeto

Em desenvolvimento.

As operações CRUD de veículos estão implementadas no código. Os testes dos endpoints ainda serão realizados e documentados.

---

*FreteFlow API — Construindo conhecimento através da prática.*