# Baozi Store – API REST

API REST simples para a Baozi Store (loja de pão chinês), feita com Java 17, Spring Boot 3, Spring Data JPA e banco H2.

## Como rodar

1. Abra a pasta no IntelliJ IDEA (ou Eclipse/VS Code com extensão Java) como projeto Maven.
2. Aguarde o download das dependências.
3. Execute a classe `BaoziStoreApplication`.
4. A API sobe em `http://localhost:8080`. Console do banco: `http://localhost:8080/h2-console`
   (JDBC URL `jdbc:h2:file:./data/baozistore`, usuário `sa`, senha em branco).

Pela linha de comando (com Maven instalado): `mvn spring-boot:run`

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| POST | /clientes, /produtos, /pedidos | Cria |
| GET | /clientes, /produtos, /pedidos | Lista todos |
| GET | /{recurso}/{id} | Consulta por ID |
| PUT | /{recurso}/{id} | Atualiza (opcional) |
| DELETE | /{recurso}/{id} | Apaga |

Exemplo de corpo para criar pedido:

```json
{ "clienteId": 1, "produtoId": 1, "quantidade": 6 }
```

## Estrutura

- `model` – entidades JPA (Cliente, Produto, Pedido) e o DTO PedidoRequest
- `repository` – interfaces Spring Data JPA
- `controller` – controllers REST
