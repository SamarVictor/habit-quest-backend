
# 🎯 Habit Quest - Backend Java Spring Boot

Backend completo em Java Spring Boot para o sistema de gamificação de hábitos **Habit Quest**.

## 📋 Índice

- [Tecnologias](#tecnologias)
- [Arquitetura](#arquitetura)
- [Pré-requisitos](#pré-requisitos)
- [Instalação e Configuração](#instalação-e-configuração)
- [Deploy](#deploy)
- [API Endpoints](#api-endpoints)
- [Conectando o Frontend Next.js](#conectando-o-frontend-nextjs)
- [Variáveis de Ambiente](#variáveis-de-ambiente)

---

## 🚀 Tecnologias

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security** com JWT Authentication
- **Spring Data JPA** com Hibernate
- **PostgreSQL** (banco de dados)
- **Maven** (gerenciador de dependências)
- **Lombok** (redução de boilerplate)
- **BCrypt** (criptografia de senhas)

---

## 🏗️ Arquitetura

```
com.habitquest/
├── config/           # Configurações (Security, CORS, DataSeeder)
├── controller/       # Controllers REST
├── dto/              # Data Transfer Objects
├── exception/        # Exceções customizadas e handlers
├── model/            # Entidades JPA
├── repository/       # Repositórios Spring Data
├── security/         # Filtros JWT e UserDetailsService
├── service/          # Lógica de negócio
└── util/             # Utilitários (JwtUtil)
```

---

## ⚙️ Pré-requisitos

- **Java 17+** instalado
- **Maven 3.8+** instalado
- **PostgreSQL 14+** rodando
- Conta em um provedor de hospedagem (Heroku, AWS, Railway, etc.)

---

## 📦 Instalação e Configuração

### 1. Clone o Repositório

```bash
cd /home/ubuntu/habit_quest_java_backend
```

### 2. Configure o Banco de Dados PostgreSQL

Crie um banco de dados no PostgreSQL:

```sql
CREATE DATABASE habitquest;
```

### 3. Configure as Variáveis de Ambiente

Crie um arquivo `.env` ou configure diretamente no `application.yml`:

```yaml
# application.yml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/habitquest
    username: seu_usuario
    password: sua_senha

jwt:
  secret: sua-chave-secreta-256-bits-minimo-32-caracteres
```

### 4. Compile o Projeto

```bash
mvn clean install
```

### 5. Execute Localmente

```bash
mvn spring-boot:run
```

O servidor estará rodando em `http://localhost:8080/api`

---

## 🌐 Deploy

### Opção 1: Heroku

```bash
# 1. Instale o Heroku CLI
# 2. Faça login
heroku login

# 3. Crie um app
heroku create habit-quest-backend

# 4. Adicione PostgreSQL
heroku addons:create heroku-postgresql:mini

# 5. Configure variáveis de ambiente
heroku config:set JWT_SECRET=sua-chave-secreta-256-bits
heroku config:set CORS_ORIGINS=https://seu-frontend.com

# 6. Deploy
git init
git add .
git commit -m "Initial commit"
heroku git:remote -a habit-quest-backend
git push heroku main
```

### Opção 2: AWS Elastic Beanstalk

```bash
# 1. Instale o EB CLI
pip install awsebcli

# 2. Inicialize o projeto
eb init -p java-17 habit-quest-backend

# 3. Crie o ambiente
eb create habit-quest-env

# 4. Configure variáveis de ambiente no Console AWS
# 5. Deploy
eb deploy
```

### Opção 3: Railway

1. Acesse [railway.app](https://railway.app)
2. Clique em **New Project** → **Deploy from GitHub**
3. Selecione o repositório
4. Railway detectará automaticamente o projeto Spring Boot
5. Configure as variáveis de ambiente no painel
6. Deploy automático!

### Opção 4: Docker (Para qualquer provedor)

```dockerfile
# Dockerfile
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

```bash
# Build
mvn clean package
docker build -t habit-quest-backend .

# Run
docker run -p 8080:8080 \
  -e DATABASE_URL=jdbc:postgresql://host:5432/habitquest \
  -e JWT_SECRET=sua-chave-secreta \
  habit-quest-backend
```

---

## 📡 API Endpoints

### Autenticação

| Método | Endpoint | Descrição | Auth |
|--------|----------|-----------|------|
| POST | `/api/auth/signup` | Registro de usuário | Não |
| POST | `/api/auth/login` | Login de usuário | Não |

**Exemplo de Requisição (Login):**

```json
POST /api/auth/login
{
  "email": "joao@test.com",
  "password": "senha123"
}
```

**Exemplo de Resposta:**

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "user": {
    "id": "uuid",
    "name": "João Silva",
    "email": "joao@test.com",
    "points": 0,
    "level": 1,
    "isAdmin": false
  }
}
```

### Missões

| Método | Endpoint | Descrição | Auth |
|--------|----------|-----------|------|
| GET | `/api/missions` | Listar missões | Sim |
| GET | `/api/missions/{id}` | Detalhe de missão | Sim |
| POST | `/api/missions` | Criar missão | Sim |
| PUT | `/api/missions/{id}` | Atualizar missão | Sim |
| DELETE | `/api/missions/{id}` | Deletar missão | Sim |

### Check-ins

| Método | Endpoint | Descrição | Auth |
|--------|----------|-----------|------|
| GET | `/api/checkins` | Listar check-ins | Sim |
| POST | `/api/checkins` | Fazer check-in | Sim |

### Conquistas

| Método | Endpoint | Descrição | Auth |
|--------|----------|-----------|------|
| GET | `/api/achievements` | Listar conquistas | Sim |
| POST | `/api/achievements/check` | Verificar novas conquistas | Sim |

### Recompensas

| Método | Endpoint | Descrição | Auth |
|--------|----------|-----------|------|
| GET | `/api/rewards` | Listar recompensas | Sim |
| GET | `/api/rewards/{id}` | Detalhe de recompensa | Sim |
| POST | `/api/rewards` | Criar recompensa (Admin) | Sim |
| PUT | `/api/rewards/{id}` | Atualizar recompensa (Admin) | Sim |
| DELETE | `/api/rewards/{id}` | Deletar recompensa (Admin) | Sim |
| POST | `/api/rewards/{id}/redeem` | Resgatar recompensa | Sim |
| GET | `/api/rewards/redemptions` | Histórico de resgates | Sim |

### Dashboard

| Método | Endpoint | Descrição | Auth |
|--------|----------|-----------|------|
| GET | `/api/dashboard/stats` | Estatísticas do usuário | Sim |

---

## 🔗 Conectando o Frontend Next.js

Após fazer o deploy do backend, você precisa configurar o frontend Next.js para conectar à API Java.

### 1. Crie/Atualize o `.env.local` no Frontend

```bash
cd /home/ubuntu/habit_quest/nextjs_space
```

Crie/edite o arquivo `.env.local`:

```bash
# URL do backend Java (substitua pela sua URL de deploy)
NEXT_PUBLIC_API_URL=https://sua-api-backend.herokuapp.com/api

# Mantenha as outras variáveis existentes
DATABASE_URL=postgresql://...
NEXTAUTH_SECRET=...
NEXTAUTH_URL=...
```

### 2. Crie um Arquivo de Configuração da API

```bash
# /home/ubuntu/habit_quest/nextjs_space/lib/api-config.ts
```

```typescript
export const API_BASE_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080/api';

export const apiClient = {
  async fetch(endpoint: string, options: RequestInit = {}) {
    const token = typeof window !== 'undefined' 
      ? localStorage.getItem('auth_token') 
      : null;

    const headers = {
      'Content-Type': 'application/json',
      ...(token && { Authorization: `Bearer ${token}` }),
      ...options.headers,
    };

    const response = await fetch(`${API_BASE_URL}${endpoint}`, {
      ...options,
      headers,
    });

    if (!response.ok) {
      const error = await response.json();
      throw new Error(error.message || 'API Error');
    }

    return response.json();
  },

  get(endpoint: string) {
    return this.fetch(endpoint, { method: 'GET' });
  },

  post(endpoint: string, data: any) {
    return this.fetch(endpoint, {
      method: 'POST',
      body: JSON.stringify(data),
    });
  },

  put(endpoint: string, data: any) {
    return this.fetch(endpoint, {
      method: 'PUT',
      body: JSON.stringify(data),
    });
  },

  delete(endpoint: string) {
    return this.fetch(endpoint, { method: 'DELETE' });
  },
};
```

### 3. Exemplo de Uso nos Componentes

```typescript
// Exemplo: Buscar missões
import { apiClient } from '@/lib/api-config';

export default function MissionsPage() {
  const [missions, setMissions] = useState([]);

  useEffect(() => {
    apiClient.get('/missions')
      .then(data => setMissions(data))
      .catch(error => console.error(error));
  }, []);

  // ... resto do componente
}
```

### 4. Atualize o NextAuth para usar o Backend Java

```typescript
// /home/ubuntu/habit_quest/nextjs_space/lib/auth.ts
import { apiClient, API_BASE_URL } from './api-config';

export const authOptions: NextAuthOptions = {
  providers: [
    CredentialsProvider({
      credentials: {
        email: { type: 'email' },
        password: { type: 'password' },
      },
      async authorize(credentials) {
        try {
          const response = await fetch(`${API_BASE_URL}/auth/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(credentials),
          });

          if (!response.ok) throw new Error('Invalid credentials');

          const data = await response.json();
          
          // Salvar token
          if (typeof window !== 'undefined') {
            localStorage.setItem('auth_token', data.token);
          }

          return {
            id: data.user.id,
            name: data.user.name,
            email: data.user.email,
            points: data.user.points,
          };
        } catch (error) {
          return null;
        }
      },
    }),
  ],
  // ... resto da configuração
};
```

---

## 🔒 Variáveis de Ambiente

| Variável | Descrição | Exemplo |
|----------|-----------|---------|
| `DATABASE_URL` | URL do PostgreSQL | `jdbc:postgresql://localhost:5432/habitquest` |
| `DATABASE_USERNAME` | Usuário do banco | `postgres` |
| `DATABASE_PASSWORD` | Senha do banco | `sua_senha` |
| `JWT_SECRET` | Chave secreta JWT (mínimo 32 caracteres) | `sua-chave-secreta-256-bits` |
| `JWT_EXPIRATION` | Tempo de expiração do token (ms) | `86400000` (24h) |
| `CORS_ORIGINS` | URLs permitidas para CORS | `http://localhost:3000,https://seu-app.com` |
| `PORT` | Porta do servidor | `8080` |

---

## 👥 Usuários Padrão (Seed)

Após o primeiro deploy, os seguintes usuários são criados automaticamente:

**Admin:**
- Email: `admin@habitquest.com`
- Senha: `admin123`

**Usuário Teste:**
- Email: `joao@test.com`
- Senha: `senha123`

---

## 📊 Estrutura do Banco de Dados

O Hibernate criará automaticamente as seguintes tabelas:

- `users` - Usuários
- `missions` - Missões
- `mission_categories` - Categorias de missões
- `check_ins` - Check-ins de missões
- `achievements` - Conquistas
- `user_achievements` - Conquistas desbloqueadas por usuários
- `rewards` - Recompensas
- `reward_redemptions` - Resgates de recompensas

---

## 🛠️ Comandos Úteis

```bash
# Compilar
mvn clean install

# Executar testes
mvn test

# Executar localmente
mvn spring-boot:run

# Criar JAR
mvn package

# Limpar build
mvn clean

# Ver logs (Heroku)
heroku logs --tail -a habit-quest-backend

# Acessar banco (Heroku)
heroku pg:psql -a habit-quest-backend
```

---

## 🐛 Troubleshooting

### Erro de Conexão com o Banco

Verifique se o PostgreSQL está rodando:

```bash
sudo service postgresql status
```

### Erro de CORS

Adicione a URL do frontend no `application.yml`:

```yaml
cors:
  allowed-origins: https://seu-frontend.com,http://localhost:3000
```

### Token JWT Inválido

Certifique-se de que o `JWT_SECRET` é o mesmo em todos os ambientes e tem pelo menos 32 caracteres.

---

## 📝 Licença

Este projeto é parte do sistema Habit Quest e foi desenvolvido para fins educacionais.

---

## 📧 Suporte

Para dúvidas ou problemas, abra uma issue no repositório ou entre em contato.

---

**✅ Pronto! Seu backend Java está completo e pronto para deploy! 🚀**
