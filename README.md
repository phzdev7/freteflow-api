# 🚚 FreteFlow API

**Transportation Management REST API**

API REST desenvolvida em Java e Spring Boot para gerenciamento de operações logísticas, clientes, veículos, cotações de frete e acompanhamento de transportes.

O FreteFlow é um projeto de aprendizado e portfólio, desenvolvido com foco em boas práticas de programação Back-end, arquitetura em camadas e integração com banco de dados relacional.

## 🎯 Objetivo

Desenvolver uma API capaz de centralizar operações de uma empresa de transporte de cargas, permitindo gerenciar solicitações de frete, calcular cotações e acompanhar entregas.

## 🛠️ Tecnologias

- Java 25
- Spring Boot 4.2
- Maven
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL 8
- MySQL Connector/J
- Git e GitHub

## 🏗️ Arquitetura

O projeto utiliza uma arquitetura em camadas:

- **Controller:** recebe e responde às requisições HTTP.
- **Service:** concentra as regras de negócio.
- **Repository:** realiza o acesso aos dados utilizando Spring Data JPA.
- **Model:** representa as entidades do sistema.

### 📁 Estrutura do projeto

```text
com.freteflow
├── controller
├── model
├── repository
├── service
└── FreteflowApplication.java
```

## 🗄️ Banco de dados

O projeto utiliza MySQL como sistema de gerenciamento de banco de dados.

A integração é realizada através do Spring Data JPA e Hibernate.

As entidades mapeadas atualmente são:

- `Cliente`
- `Frete`
- `Veiculos`

O Hibernate está configurado para atualizar automaticamente a estrutura das tabelas durante o desenvolvimento.

## 📦 Funcionalidades

### Implementadas

- [x] Configuração inicial do Spring Boot.
- [x] Integração com MySQL.
- [x] Configuração do Spring Data JPA.
- [x] Mapeamento das entidades com Hibernate.
- [x] Criação automática das tabelas no banco de dados.
- [x] Endpoint básico para verificação da API.

### Em desenvolvimento / planejadas

- [ ] Cadastro e gerenciamento de clientes.
- [ ] Cadastro e gerenciamento de veículos.
- [ ] Criação de solicitações de frete.
- [ ] Cálculo de cotações.
- [ ] Gerenciamento de transportes.
- [ ] Acompanhamento de status das entregas.
- [ ] Validação de dados.
- [ ] Tratamento global de exceções.
- [ ] Autenticação e controle de acesso.
- [ ] Relatórios operacionais.

## 📚 Objetivos de aprendizado

Durante o desenvolvimento, serão estudados:

- Desenvolvimento de APIs REST.
- Programação Orientada a Objetos com Java.
- Spring Boot e seu ecossistema.
- Persistência de dados com JPA e Hibernate.
- Arquitetura em camadas.
- Validação e tratamento de exceções.
- Autenticação e segurança.
- Testes automatizados.
- Documentação de APIs.

## 🚧 Status do projeto

**Em desenvolvimento.**

O FreteFlow está sendo construído gradualmente, começando pela estrutura da API, integração com banco de dados e persistência de entidades, evoluindo posteriormente para as regras de negócio e funcionalidades logísticas.

## 👨‍💻 Desenvolvedor

**Paulo Henrique**

- GitHub: [@phzdev7](https://github.com/phzdev7)
- LinkedIn: [Paulo Henrique](https://www.linkedin.com/in/paulo-henrique-alves-rodrigues/)

---

*FreteFlow API — Construindo conhecimento através da prática.*
