# MiniCRM API

Este projeto é uma API REST simples para gerenciamento de Clientes e Contatos, desenvolvida como um teste técnico para demonstrar fundamentos de Spring Boot e JPA.

## 🚀 Tecnologias

- **Java 17**
- **Spring Boot 3.x** (Web, Data JPA, DevTools)
- **H2 Database** (Banco em memória)
- **Lombok** (Boilerplate code reduction)

## 🏃 Como Rodar

1. Certifique-se de ter o Java 17 instalado.
2. No terminal, na raiz do projeto, execute:

   **Windows:**
   ```powershell
   ./mvnw clean spring-boot:run
   ```

   **Linux/Mac:**
   ```bash
   ./mvnw clean spring-boot:run
   ```

A aplicação iniciará na porta `8080`.

## 🗄️ Banco de Dados (H2 Console)

O banco de dados roda em memória. Para acessar o console administrativo:

- **URL:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
- **JDBC URL:** `jdbc:h2:mem:minicrm`
- **User:** `sa`
- **Password:** (deixe em branco)

## 🔌 Endpoints da API

Aqui estão exemplos de requisições para testar (Postman, Insomnia ou via cURL).

### Clientes

**1. Criar Cliente**
`POST /clientes`
```json
{
  "nome": "João da Silva",
  "email": "joao@exemplo.com"
}
```

**2. Listar Clientes**
`GET /clientes`

**3. Buscar Cliente (ID)**
`GET /clientes/{id}`

**4. Atualizar Cliente**
`PUT /clientes/{id}`
```json
{
  "nome": "João S. Atualizado",
  "email": "joao@novomail.com"
}
```

**5. Deletar Cliente**
`DELETE /clientes/{id}`
*(Nota: Deletar um cliente remove todos os seus contatos automaticamente - Cascade)*

### Contatos

**1. Adicionar Contato a um Cliente**
`POST /contatos/{clienteId}`
```json
{
  "tipo": "Telefone",
  "valor": "(11) 99999-8888"
}
```

**2. Listar Todos os Contatos**
`GET /contatos`

**3. Deletar Contato**
`DELETE /contatos/{id}`

## 📋 Estrutura do Projeto

- **model/**: Entidades JPA (`Cliente`, `Contato`).
- **repository/**: Interfaces `JpaRepository`.
- **controller/**: Camada REST contendo os endpoints.
