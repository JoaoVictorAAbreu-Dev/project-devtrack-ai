# DevTrack AI

Plataforma de produtividade para desenvolvedores, com foco em projetos, tarefas, metas de estudo, deadlines e resumos semanais com recomendações explicáveis.

## Visão Geral

O DevTrack AI foi pensado como um produto de portfólio para demonstrar entrega full stack com uma proposta clara: ajudar a organizar trabalho técnico sem transformar o sistema em um CRUD genérico.

O fluxo principal é:

1. cadastrar projetos e áreas de foco
2. registrar tarefas e metas de estudo
3. calcular situação semanal de produtividade
4. gerar insights objetivos sobre risco, atraso e próximo passo

## Proposta do Produto

O diferencial do projeto é a camada de inteligência explicável. Em vez de depender de uma IA caixa-preta, o sistema produz recomendações com base em sinais concretos:

- quantidade de tarefas vencidas
- volume de trabalho aberto
- metas de estudo em atraso
- proximidade de deadlines
- tempo dedicado na semana

Isso permite justificar a priorização de forma simples e profissional.

## Funcionalidades

- autenticação JWT com usuário de demonstração
- visão consolidada de projetos ativos
- consulta de tarefas persistidas em PostgreSQL
- metas de estudo com progresso percentual
- resumo semanal com métricas e tendências
- recomendações automáticas de foco
- indicadores de carga, atraso e consistência

## Stack

### Backend

- Java 21
- Spring Boot
- Spring Web
- Spring Security
- Spring Data JPA
- Bean Validation
- OpenAPI

### Frontend

- React
- TypeScript
- Vite

### Infra

- Docker
- Docker Compose
- PostgreSQL

## Estrutura

```text
backend/
  src/main/java/com/joaovictor/devtrackai/
  src/main/resources/
frontend/
  src/
docker-compose.yml
.env.example
check-local.cmd
start-local.cmd
start-frontend.cmd
```

## Como rodar

### Docker

```bash
docker compose up --build
```

### Backend

```bash
cd backend
mvn spring-boot:run
```

### Frontend

```bash
cd frontend
npm install
npm run dev
```

## Ambiente

Copie `.env.example` para `.env` quando quiser customizar portas e URL da API.

## Credenciais de Demonstração

- usuário: `devtrack.admin`
- senha: `devtrack@123`

## Próximos passos

- persistência em PostgreSQL
- autenticação JWT
- histórico semanal por usuário
- exportação de resumo em PDF
- testes automatizados
