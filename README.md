# Sistema de Compra de Ingressos

Sistema completo de compra de ingressos desenvolvido com arquitetura de microserviços e arquitetura hexagonal.

## 📁 Estrutura do Projeto

```
eventos_sistema/
└── 1146AN-nginx-main/              # Microserviços
    ├── service-discovery/          # Eureka Server (descoberta de serviços)
    ├── gateway-service/            # API Gateway (Spring Cloud Gateway)
    ├── auth-service/               # Serviço de Autenticação
    ├── ticket-service/             # Serviço de Compra de Ingressos ⭐
    ├── docker-compose.yml          # Orquestração dos serviços
    └── nginx.conf                  # Load balancer
```

## 🚀 Serviços

### 1. **Service Discovery** (Porta 8761)
- Eureka Server
- Descoberta dinâmica de serviços
- Dashboard: http://localhost:8761

### 2. **Auth Service** (Porta 8084)
- Autenticação e autorização
- Geração de tokens JWT
- Gerenciamento de usuários
- Roles: USER, ORGANIZER, ADMIN

### 3. **Gateway Service** (Porta 8080)
- API Gateway (ponto único de entrada)
- Roteamento de requisições
- Validação de JWT
- Controle de acesso baseado em roles

### 4. **Ticket Service** (Porta 8085) ⭐ **NOVO**
Sistema de compra de ingressos com arquitetura hexagonal:

**Funcionalidades:**
- ✅ Cadastro e autenticação de usuários
- ✅ Visualização pública de eventos
- ✅ Pesquisa de eventos por nome
- ✅ Criação de eventos (ORGANIZER)
- ✅ Compra de ingressos com múltiplos participantes
- ✅ Validação de disponibilidade
- ✅ Histórico de compras
- ✅ Dashboard de vendas (ORGANIZER)
- ✅ Geração de códigos únicos

**Arquitetura Hexagonal:**
- Domain: Entidades e regras de negócio
- Application: Casos de uso
- Infrastructure: Adaptadores (JPA, REST, Security)

## 🛠️ Tecnologias

- **Java 17**
- **Spring Boot 3.2.5**
- **Spring Cloud** (Gateway, Eureka)
- **Spring Security + JWT**
- **Spring Data JPA**
- **H2 Database** (desenvolvimento)
- **PostgreSQL** (produção)
- **Docker & Docker Compose**
- **Nginx** (load balancer)
- **Maven**

## 🐳 Como Rodar com Docker

### 1. Clone o repositório
```bash
git clone https://github.com/IsabeleVitoriaPires/eventos_sistema.git
cd eventos_sistema
git checkout claude/session-011CUYM9XJGpPfB6qNAQuPtQ
```

### 2. Suba os serviços
```bash
cd 1146AN-nginx-main
docker-compose up --build
```

### 3. Aguarde todos os serviços iniciarem
- Service Discovery: ✅
- Auth Service: ✅
- Gateway Service: ✅
- Ticket Service: ✅

## 📡 Endpoints Principais

### Acesso via Gateway (Porta 8080)

#### **Público (sem autenticação)**
- `GET /api/events` - Listar eventos
- `GET /api/events/search?name=...` - Pesquisar eventos
- `POST /api/users/register` - Cadastro
- `POST /api/auth/login` - Login

#### **USER (requer autenticação)**
- `POST /api/tickets/purchase` - Comprar ingressos
- `GET /api/tickets/my-purchases` - Minhas compras

#### **ORGANIZER**
- `POST /api/events` - Criar evento
- `GET /api/dashboard` - Dashboard de vendas

## 🧪 Testando a API

### 1. Cadastrar usuário
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "joao@email.com",
    "password": "senha123",
    "firstName": "João",
    "lastName": "Silva"
  }'
```

### 2. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "joao@email.com",
    "password": "senha123"
  }'
```
Salve o `token` retornado!

### 3. Listar eventos
```bash
curl http://localhost:8080/api/events
```

### 4. Criar evento (ORGANIZER)
```bash
curl -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer SEU_TOKEN" \
  -d '{
    "name": "Show de Rock",
    "description": "Show incrível!",
    "eventDate": "2025-12-31T20:00:00",
    "location": "Estádio XYZ",
    "ticketPrice": 150.00,
    "totalTickets": 1000
  }'
```

### 5. Comprar ingressos (USER)
```bash
curl -X POST http://localhost:8080/api/tickets/purchase \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer SEU_TOKEN" \
  -d '{
    "eventId": 1,
    "attendees": [
      {
        "fullName": "João Silva",
        "cpf": "12345678901",
        "email": "joao@email.com",
        "birthDate": "1990-01-15"
      }
    ]
  }'
```

## 📊 Portas dos Serviços

| Serviço | Porta | URL |
|---------|-------|-----|
| Gateway | 8080 | http://localhost:8080 |
| Auth Service | 8084 | http://localhost:8084 |
| Ticket Service | 8085 | http://localhost:8085 |
| Service Discovery | 8761 | http://localhost:8761 |
| Nginx | 80 | http://localhost |

## 🔐 Roles e Permissões

- **USER** (nível 1): Compra de ingressos
- **ORGANIZER** (nível 2): Criar eventos + Dashboard
- **ADMIN** (nível 3): Acesso total

## 📚 Documentação

- [Ticket Service - Arquitetura Hexagonal](./1146AN-nginx-main/ticket-service/ARCHITECTURE.md)
- [Ticket Service - README](./1146AN-nginx-main/ticket-service/README.md)
- [Auth Service - README](./1146AN-nginx-main/auth-service/README.md)
- [Gateway Service - README](./1146AN-nginx-main/gateway-service/README.md)

## 🏗️ Arquitetura

```
┌─────────────────────────────────────────────────┐
│              Nginx (Load Balancer)              │
│                   Port 80                       │
└─────────────────────┬───────────────────────────┘
                      │
┌─────────────────────▼───────────────────────────┐
│           Gateway Service (Port 8080)           │
│         - Roteamento                            │
│         - Autenticação JWT                      │
│         - Autorização por roles                 │
└─────────────┬───────────────┬───────────────────┘
              │               │
    ┌─────────▼──────┐   ┌───▼────────────┐
    │  Auth Service  │   │ Ticket Service │
    │   (Port 8084)  │   │  (Port 8085)   │
    │                │   │                │
    │  - JWT         │   │  - Eventos     │
    │  - Users       │   │  - Ingressos   │
    │  - Roles       │   │  - Compras     │
    └────────────────┘   │  - Dashboard   │
                         └────────────────┘
              │
    ┌─────────▼──────────┐
    │ Service Discovery  │
    │    (Port 8761)     │
    │   Eureka Server    │
    └────────────────────┘
```

## 👥 Autor

Desenvolvido por Isabele Vitoria Pires

## 📄 Licença

Este projeto é open source.
