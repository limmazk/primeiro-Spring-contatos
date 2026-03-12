# Contatos - Spring Boot API

Uma aplicação simples de gerenciamento de contatos desenvolvida com Spring Boot. O projeto oferece uma API REST para criar, listar e buscar contatos.

## Sobre o Projeto

**Contatos** é uma aplicação educacional que demonstra os conceitos fundamentais do Spring Boot, incluindo:
- Arquitetura em camadas (Controller, Service, Model)
- APIs REST
- Injeção de dependências
- Manipulação de dados em memória

## Tecnologias

- **Java 21**
- **Spring Boot 4.0.3**
- **Spring Web MVC**
- **Maven**


## Endpoints da API

### 1. Listar todos os contatos
```
GET /contacts
```
**Resposta:** Lista de todos os contatos cadastrados

### 2. Criar novo contato
```
POST /contacts
Content-Type: application/json

{
  "name": "João Silva",
  "email": "joao@example.com",
  "phone": "(11) 98765-4321"
}
```
**Resposta:** Contato criado com ID gerado automaticamente

### 3. Buscar contato por email
```
GET /contacts/{email}?size=3
```
**Parâmetros:**
- `email` (path): Email do contato a buscar
- `size` (query, opcional): Tamanho da resposta (padrão: 3)

**Resposta:** Contato encontrado ou mensagem de erro 400


## Exemplos de Uso

### Criar um contato
```bash
curl -X POST http://localhost:8080/contacts \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Maria Santos",
    "email": "maria@example.com",
    "phone": "(11) 99999-8888"
  }'
```


## Melhorias Futuras

- Integração com banco de dados (JPA/Hibernate)
- Validação de entrada com Bean Validation
- Tratamento de exceções mais robusto
- Autenticação e autorização
- Testes unitários e de integração
- Documentação Swagger/OpenAPI
