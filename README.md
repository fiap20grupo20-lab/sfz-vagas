# sfz-vagas
Sus Fila Zero - Reaproveitamento inteligente de vagas

## Executar

Requisito: Java 21. O Maven Wrapper baixa e usa automaticamente a versão 3.9.9 do Maven.

```bash
./mvnw spring-boot:run
```

O servidor inicia na porta `8084`.

## Endpoints

- `GET http://localhost:8084/health` — verifica o status da aplicação.
- `http://localhost:8084/swagger-ui/index.html` — documentação interativa da API.
- `http://localhost:8084/v3/api-docs` — especificação OpenAPI em JSON.

## Estrutura MVC

- `controller` — recebe as requisições HTTP.
- `service` — concentra a lógica da aplicação.
- `model` — define os dados retornados pela API.

Como a aplicação é uma API REST, a resposta JSON é a representação da view.

Para executar os testes:

```bash
./mvnw test
```
