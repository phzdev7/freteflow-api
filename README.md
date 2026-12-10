## 🚀 Funcionalidades

### Gerenciamento de veículos (CRUD)

- [x] Cadastrar veículos
- [x] Listar todos os veículos
- [x] Buscar veículo por ID
- [x] Atualizar dados de veículos
- [x] Excluir veículos

### Tecnologias utilizadas

- Java 25
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven

## 🔗 Endpoints da API

Base URL: `http://localhost:8080`

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/veiculos` | Cadastrar veículo |
| GET | `/api/veiculos` | Listar veículos |
| GET | `/api/veiculos/{id}` | Buscar veículo por ID |
| PUT | `/api/veiculos/{id}` | Atualizar veículo |
| DELETE | `/api/veiculos/{id}` | Excluir veículo |

### Exemplo de cadastro (POST)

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

### Exemplo de atualização (PUT)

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

> Observação: os endpoints estão implementados no código. O funcionamento precisa ser validado por testes.teFlow API — Construindo conhecimento através da prática.*
