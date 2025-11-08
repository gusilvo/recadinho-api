# Recado de Estrela - Backend

Resumo
---
Backend do projeto "Recado de Estrela". Produto: venda de "constelações" com diferentes formatos formadas por mensagens — a cada dia uma nova mensagem é liberada para o destinatário. Projeto realizado em maio/2025 pronto para produção e integrado com um frontend.

Ideia do produto
---
Usuário compra uma constelação contendo N mensagens. Após a compra e pagamento confirmado, o destinatário recebe acesso à constelação e, diariamente, uma nova mensagem é liberada automaticamente (controle por `nextRequestMessageDate`).

Tecnologias
---
- Java 21 / Spring Boot
- Spring Security (CORS, CSRF, filtros)
- Spring Data JPA (Postgres)
- MercadoPago SDK (checkout / webhooks)
- Jakarta Validation (@Valid / constraints)
- Docker
- .env via spring-dotenv (carregamento de variáveis de ambiente)
- Maven (build)

Arquitetura
---
![Arquitetura](arch.png)

Principais endpoints
---
- POST /api/order/checkout — cria pedido + preferência (retorna preferenceId / init point)
- POST /api/webhook/mercadopago — webhook para updates de pagamento
- GET /api/constellation/{id} — obtém constelação pública
- GET /api/new-star/{id} — obtém uma nova estrela

Configuração (local)
---
1. Pré-requisitos:
   - Java 21, Maven, Docker (se usar)
   - PostgreSQL acessível
2. Copie o arquivo de ambiente (.env.example → .env) e preencha as variáveis
3. Rodar local:
```bash
mvn clean install
mvn spring-boot:run
# acessa: http://localhost:8080
```

Docker
---
Build (com build-args ou deixe arrumar em runtime):
```bash
docker build --build-arg DB_URL="${DB_URL}" \
  --build-arg DB_USERNAME="${DB_USERNAME}" \
  --build-arg DB_PASSWORD="${DB_PASSWORD}" \
  -t recadinho-backend .
```
Run:
```bash
docker run --env-file .env -p 8080:8080 recadinho-backend
```

Validações
---
- DTOs com `@Valid` e constraints (`@NotBlank`, `@Email`, `@Size`).
- Validador custom para validar número máximo de mensagens por tipo de constelação.

Possíveis Melhorias
---
- Refatoração de atributos hardcoded, garantindo maior flexibilidade e facilidade de manutenção (Ex: Produtos).
- Extração de funções extensas, visando melhor legibilidade e reutilização do código.
- Criação de testes unitários para aumentar a cobertura e a confiabilidade do sistema.
- Implementação de arquitetura hexagonal, reduzindo o acoplamento entre as regras de negócio e as camadas de infraestrutura (ex.: provedores SMTP, APIs de pagamento e o banco de dados).
- Correção e reorganização da arquitetura do projeto, incluindo a separação adequada entre DTOs e models.
- Aplicação mais contundente dos princípios de REST API.
