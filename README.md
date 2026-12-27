
 **Baozi Loja - Projeto Acadêmico API REST**
 
API REST para gerenciamento de uma loja de baozi (*um tipo de pãozinho chinês*), desenvolvida com **Java 21** e **Spring Boot**. O sistema permite cadastrar e gerenciar **clientes**, **produtos** e **pedidos**, com persistência em **MySQL**.

**SOBRE O PROJETO**
A Baozi Loja é um projeto back-end que implementa as operações básicas (CRUD) de uma loja, 
organizado em camadas (controller, service e repository). Ele foi construído para praticar o desenvolvimento de APIs REST com o ecossistema Spring.

**FUNCIONALIDADES**
- **Clientes:** cadastrar, listar, consultar por ID e excluir
- **Produtos:** cadastrar, listar, atualizar, consultar por ID e excluir
- **Pedidos:** cadastrar, listar, consultar por ID e excluir


**TECNOLOGIAS**

| Tecnologia | Uso |
|---|---|
| Java 21 | Linguagem |
| Spring Boot 4.1.2 | Framework |
| Spring Web MVC | Camada REST |
| Spring Data JPA / Hibernate | Persistência e mapeamento objeto-relacional |
| MySQL | Banco de dados |
| Maven | Gerenciamento de dependências e build |

---

**ARQUITETURA**
O projeto segue uma arquitetura em camadas:

```
Controller  →  Service  →  Repository  →  Banco de dados (MySQL)
```

```
ProjetoBaozi/baozi-loja/baozi-loja/
└── src/main/java/com/ester/baozi_loja/
    ├── BaoziLojaApplication.java
    ├── controller/    # Endpoints REST (Cliente, Produto, Pedido)
    ├── service/       # Regras de negócio
    ├── repository/    # Interfaces JpaRepository
    └── model/         # Entidades JPA
```

**MODELO DE DADOS**

**Cliente**(tabela `cliente`)

| Campo | Tipo | Observação |
|---|---|---|
| id | Long | Chave primária, auto incremento |
| nome | String | Obrigatório |
| clienteDesde | LocalDate | Data de início como cliente |

**Produto** (tabela `produto`)

| Campo | Tipo | Observação |
|---|---|---|
| id | Long | Chave primária, auto incremento |
| nome | String | Obrigatório |
| preco | BigDecimal | Obrigatório (precisão 10, escala 2) |
| estoque | Boolean | Obrigatório (indica disponibilidade) |

**Pedido** (tabela `pedidos`)

| Campo | Tipo | Observação |
|---|---|---|
| id | Long | Chave primária, auto incremento |
| clienteId | Long | Obrigatório, ID do cliente |
| produtoId | Long | Obrigatório, ID do produto |
| quantidade | Integer | Obrigatório |



 **ENDPOINTS**

Os três recursos têm o mesmo conjunto de operações:

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/clientes`, `/produtos`, `/pedidos` | Cadastra um registro |
| `GET` | `/clientes`, `/produtos`, `/pedidos` | Lista todos os registros |
| `GET` | `/clientes/{id}`, `/produtos/{id}`, `/pedidos/{id}` | Consulta um registro por ID |
| `DELETE` | `/clientes/{id}`, `/produtos/{id}`, `/pedidos/{id}` | Exclui um registro |
| `PUT` | `/produtos/{id}` | Atualiza um registro |
---

**EXEMPLOS DE REQUISIÇÃO**

**Cadastrar cliente**

```http
POST /clientes
Content-Type: application/json

{
  "nome": "Maria Silva",
  "clienteDesde": "2026-01-15"
}
```

**Cadastrar produto**

```http
POST /produtos
Content-Type: application/json

{
  "nome": "Baozi de carne",
  "preco": 12.50,
  "estoque": true
}
```
**Atualizar produto**
```http
PUT /produtos/1
Content-Type: application/json

{
  "nome": "Baozi de carne",
  "preco": 15.00,
  "estoque": true
}
```
**Cadastrar pedido**

```http
POST /pedidos
Content-Type: application/json

{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 3
}
```


 ---
 
 **🔮 Os  próximos passos...**
 
Ideias de evolução do projeto:
 
- [ ] Relacionar `Pedido` com `Cliente` e `Produto` por meio de associações JPA (`@ManyToOne`)
- [ ] Adicionar validações nas entradas (Bean Validation)
- [ ] Tratamento global de exceções com respostas HTTP adequadas (404, 400)
- [ ] Endpoint de atualização (`PUT`) para os clientes
 
---
 
 **👩‍💻 Autora**
 
**Ester Rhavana**
 

