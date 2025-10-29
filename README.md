# Sistema de Compra de Ingressos

Sistema de compra de ingressos em desenvolvimento com arquitetura de microserviços.

## 📁 Estrutura do Projeto

```
eventos_sistema/
└── 1146AN-nginx-main/              # Microserviços
    ├── service-discovery/          # Eureka Server (descoberta de serviços) ✅
    ├── gateway-service/            # API Gateway (Spring Cloud Gateway) ✅
    ├── auth-service/               # Serviço de Autenticação ✅
    ├── ticket-service/             # Serviço de Ingressos ⚠️ (em desenvolvimento)
    ├── docker-compose.yml          
    └── nginx.conf                  
```

## 🚀 Serviços

### 1. **Service Discovery** (Porta 8761) ✅ Completo
- Eureka Server
- Descoberta dinâmica de serviços
- Dashboard: http://localhost:8761

### 2. **Auth Service** (Porta 8084) ✅ Completo
- Autenticação e autorização
- Geração de tokens JWT
- Gerenciamento de usuários
- Roles: **USER**, **ORGANIZER**, **ADMIN**
- Arquitetura hexagonal

### 3. **Gateway Service** (Porta 8080) ✅ Completo
- API Gateway (ponto único de entrada)
- Roteamento de requisições
- Validação de JWT
- Controle de acesso baseado em roles

### 4. **Ticket Service** (Porta 8085) ⚠️ Em Desenvolvimento
- Health check endpoint: `/api/tickets/_health`
- Estrutura básica criada
- Aguardando implementação das funcionalidades

## 🛠️ Tecnologias

- **Java 17**
- **Spring Boot 3.2.5**
- **Spring Cloud** (Gateway, Eureka)
- **Spring Security + JWT**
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
- Ticket Service: ⚠️ (básico)

## 📡 Endpoints Disponíveis

### Service Discovery
- `GET http://localhost:8761` - Dashboard Eureka

### Auth Service
- Veja documentação em: [auth-service/README.md](./1146AN-nginx-main/auth-service/README.md)

### Gateway Service  
- Veja documentação em: [gateway-service/README.md](./1146AN-nginx-main/gateway-service/README.md)

### Ticket Service (básico)
- `GET http://localhost:8085/api/tickets/_health` - Health check

## 📊 Portas dos Serviços

| Serviço | Porta | Status |
|---------|-------|--------|
| Gateway | 8080 | ✅ Completo |
| Auth Service | 8084 | ✅ Completo |
| Ticket Service | 8085 | ⚠️ Esqueleto |
| Service Discovery | 8761 | ✅ Completo |
| Nginx | 80 | ✅ Completo |

## 🔐 Roles do Sistema

- **USER** (nível 1): Usuário comum (futuro: compra de ingressos)
- **ORGANIZER** (nível 2): Organizador de eventos
- **ADMIN** (nível 3): Administrador do sistema

## 📚 Próximos Passos

- [ ] Implementar funcionalidades do ticket-service
- [ ] Adicionar módulo de eventos
- [ ] Adicionar módulo de compra de ingressos
- [ ] Implementar dashboard para organizadores

## 👥 Autor

Desenvolvido por Isabele Vitoria Pires

## 📄 Licença

Este projeto é open source.
