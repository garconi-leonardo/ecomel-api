# ECOMEL API

API REST da plataforma ECOMEL, um ecossistema de token com valorização programada. O valor do token (ECM) é controlado por um **índice global** que sobe a cada depósito e saque, e os detentores de **FAVOS** recebem parte das taxas como dividendos.

## Stack

- Java 21 e Spring Boot 3.2
- Spring Security com autenticação JWT
- Spring Data JPA, PostgreSQL e Flyway
- Lombok e MapStruct
- Springdoc OpenAPI (Swagger)
- JUnit 5, AssertJ e Testcontainers
- Docker e Docker Compose

## Regras de negócio

**Taxa de 10% em depósitos e saques**, dividida assim:

| Destino | Percentual |
|---|---|
| Lastro do índice global (valoriza o ECM) | 5,00% |
| Distribuição aos detentores de FAVOS | 4,01% |
| Taxa operacional | 0,99% |

**Saldo em ECM x saldo real.** A carteira guarda a quantidade de ECM e o saldo em reais é calculado na consulta (`saldo real = ECM x índice global`). Assim a valorização não exige atualizar todas as carteiras a cada operação.

**Dividendos de FAVOS.** O índice global acumula quanto cada FAVO já rendeu. Cada carteira guarda o último índice que recebeu, e a diferença é creditada em ECM na próxima consulta de saldo.

**Mercado de FAVOS.** Ordens de compra e venda com casamento por preço e ordem de chegada. Os saldos ficam bloqueados enquanto a ordem está aberta.

**Consistência.** Operações financeiras usam lock pessimista no índice, `@Version` nas carteiras, nova tentativa automática em conflito de concorrência e chave de idempotência (`requestKey`) em toda transação.

## Estrutura

```
src/main/java/br/com/ecomel
├── config        # segurança, CORS e auditoria
├── controller    # endpoints REST
├── domain        # entidades e enums
├── dto           # requests e responses
├── exception     # tratamento global de erros
├── repository    # Spring Data JPA
├── security      # JWT e UserDetailsService
├── service       # regras de negócio
└── util          # cálculo financeiro e gerador de código de carteira
```

## Como executar

Pré-requisitos: Java 21, Maven 3.9 e Docker.

```bash
cd ecomel-api
cp .env.example .env        # defina APP_JWT_SECRET
docker compose up -d        # PostgreSQL + API
```

Para rodar a API pela IDE ou pelo Maven, suba só o banco e informe a chave JWT:

```bash
docker compose up -d db
export APP_JWT_SECRET=<chave com pelo menos 64 caracteres>
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Testes:

```bash
mvn test
```

## Endpoints principais

| Método | Caminho | Descrição |
|---|---|---|
| POST | `/api/v1/auth/login` | Autenticação (e-mail ou código da carteira) |
| POST | `/api/v1/usuarios` | Cadastro de usuário e criação da carteira |
| GET | `/api/v1/usuarios/{id}/completo` | Dados do usuário e da carteira |
| GET | `/api/v1/carteiras/{usuarioId}` | Saldos da carteira |
| POST | `/api/v1/transacoes/deposito` | Depósito |
| POST | `/api/v1/transacoes/saque` | Saque |
| POST | `/api/v1/transacoes/transferencia` | Transferência entre carteiras |
| GET | `/api/v1/transacoes/extrato/{usuarioId}` | Extrato |
| POST | `/api/v1/ordens` | Nova ordem de compra ou venda de FAVOS |
| GET | `/api/v1/mercado-favos/book` | Livro de ofertas |

Documentação completa em `http://localhost:8080/swagger-ui.html`.

## Configuração

| Variável | Padrão | Descrição |
|---|---|---|
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://localhost:5432/ecomel` | URL do banco |
| `SPRING_DATASOURCE_USERNAME` / `SPRING_DATASOURCE_PASSWORD` | `user` / `password` | Credenciais do banco |
| `APP_JWT_SECRET` | obrigatória | Chave de assinatura do JWT |
| `APP_JWT_EXPIRATION` | `86400000` | Validade do token em ms |
| `APP_CORS_ALLOWED_ORIGINS` | `*` | Origens permitidas, separadas por vírgula |
