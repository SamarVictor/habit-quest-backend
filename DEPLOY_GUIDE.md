
# 🚀 Guia de Deploy - Habit Quest Backend Java

Este guia fornece instruções detalhadas para fazer deploy do backend Java Spring Boot em diferentes plataformas.

---

## 📋 Pré-requisitos Gerais

Antes de fazer deploy em qualquer plataforma:

1. **Compile o projeto localmente** para garantir que não há erros:
   ```bash
   mvn clean package
   ```

2. **Tenha as seguintes informações prontas**:
   - URL do banco de dados PostgreSQL
   - Usuário e senha do banco
   - JWT Secret (mínimo 32 caracteres)
   - URL do frontend (para configurar CORS)

---

## 1️⃣ Deploy no Heroku

### Passo a Passo:

```bash
# 1. Instale o Heroku CLI
curl https://cli-assets.heroku.com/install.sh | sh

# 2. Faça login
heroku login

# 3. Crie uma nova aplicação
heroku create habit-quest-backend

# 4. Adicione PostgreSQL
heroku addons:create heroku-postgresql:mini

# 5. Configure as variáveis de ambiente
heroku config:set JWT_SECRET="sua-chave-secreta-minimo-32-caracteres"
heroku config:set CORS_ORIGINS="https://seu-frontend.com,http://localhost:3000"

# 6. Inicialize Git (se ainda não foi feito)
git init
git add .
git commit -m "Initial commit"

# 7. Adicione o remote do Heroku
heroku git:remote -a habit-quest-backend

# 8. Faça o deploy
git push heroku main

# 9. Verifique os logs
heroku logs --tail

# 10. Abra a aplicação
heroku open
```

### Troubleshooting Heroku:

**Problema**: App não inicia

```bash
# Verifique os logs
heroku logs --tail -a habit-quest-backend

# Verifique as variáveis de ambiente
heroku config -a habit-quest-backend

# Reinicie o app
heroku restart -a habit-quest-backend
```

**Problema**: Erro de conexão com banco

```bash
# Verifique se o PostgreSQL está provisionado
heroku addons -a habit-quest-backend

# Acesse o banco
heroku pg:psql -a habit-quest-backend
```

---

## 2️⃣ Deploy no Railway

### Passo a Passo:

1. **Acesse** [railway.app](https://railway.app)

2. **Crie uma conta** e faça login

3. **Clique em "New Project"** → **"Deploy from GitHub repo"**

4. **Conecte seu GitHub** e selecione o repositório

5. Railway detectará automaticamente que é um projeto Spring Boot

6. **Adicione PostgreSQL**:
   - Na tela do projeto, clique em **"New"** → **"Database"** → **"Add PostgreSQL"**

7. **Configure variáveis de ambiente**:
   - Vá em **Variables**
   - Adicione:
     ```
     JWT_SECRET=sua-chave-secreta-minimo-32-caracteres
     CORS_ORIGINS=https://seu-frontend.com
     ```

8. **Deploy automático**! Railway fará o build e deploy automaticamente

9. **Obtenha a URL**:
   - Vá em **Settings** → **Generate Domain**
   - Sua URL será algo como: `https://habit-quest-backend.up.railway.app`

### Vantagens do Railway:

- ✅ Deploy automático a cada push no GitHub
- ✅ PostgreSQL incluído gratuitamente
- ✅ SSL/HTTPS automático
- ✅ Logs em tempo real
- ✅ Interface muito intuitiva

---

## 3️⃣ Deploy no AWS Elastic Beanstalk

### Passo a Passo:

```bash
# 1. Instale o EB CLI
pip install awsebcli

# 2. Configure suas credenciais AWS
aws configure

# 3. Inicialize o projeto
eb init -p java-17 habit-quest-backend --region us-east-1

# 4. Crie o ambiente
eb create habit-quest-env

# 5. Configure variáveis de ambiente
eb setenv JWT_SECRET="sua-chave-secreta-minimo-32-caracteres" \
          CORS_ORIGINS="https://seu-frontend.com" \
          DATABASE_URL="jdbc:postgresql://seu-rds-host:5432/habitquest" \
          DATABASE_USERNAME="seu_usuario" \
          DATABASE_PASSWORD="sua_senha"

# 6. Deploy
eb deploy

# 7. Abra a aplicação
eb open

# 8. Verifique os logs
eb logs
```

### Configurar RDS PostgreSQL na AWS:

1. Acesse o **Console AWS** → **RDS**
2. Clique em **Create database**
3. Escolha **PostgreSQL**
4. Configure:
   - DB instance identifier: `habitquest-db`
   - Master username: `postgres`
   - Master password: `sua_senha`
   - DB instance class: `db.t3.micro` (free tier)
5. Em **Connectivity**, escolha a mesma VPC do Elastic Beanstalk
6. Após criar, copie o **Endpoint** e use nas variáveis de ambiente

---

## 4️⃣ Deploy no Google Cloud Run

### Passo a Passo:

```bash
# 1. Instale o gcloud CLI
# https://cloud.google.com/sdk/docs/install

# 2. Faça login
gcloud auth login

# 3. Configure o projeto
gcloud config set project SEU_PROJECT_ID

# 4. Faça build da imagem Docker
gcloud builds submit --tag gcr.io/SEU_PROJECT_ID/habit-quest-backend

# 5. Deploy no Cloud Run
gcloud run deploy habit-quest-backend \
  --image gcr.io/SEU_PROJECT_ID/habit-quest-backend \
  --platform managed \
  --region us-central1 \
  --allow-unauthenticated \
  --set-env-vars "JWT_SECRET=sua-chave-secreta,CORS_ORIGINS=https://seu-frontend.com"

# 6. Configure Cloud SQL (PostgreSQL)
gcloud sql instances create habitquest-db \
  --database-version=POSTGRES_15 \
  --tier=db-f1-micro \
  --region=us-central1

# 7. Conecte o Cloud Run ao Cloud SQL
gcloud run services update habit-quest-backend \
  --add-cloudsql-instances SEU_PROJECT_ID:us-central1:habitquest-db
```

---

## 5️⃣ Deploy no DigitalOcean App Platform

### Passo a Passo:

1. **Acesse** [DigitalOcean App Platform](https://cloud.digitalocean.com/apps)

2. **Clique em "Create App"**

3. **Conecte seu GitHub** e selecione o repositório

4. **Configure o build**:
   - Build Command: `mvn clean package -DskipTests`
   - Run Command: `java -jar target/*.jar`

5. **Adicione PostgreSQL**:
   - Clique em **"Add Resource"** → **"Database"**
   - Escolha **PostgreSQL**

6. **Configure variáveis de ambiente**:
   ```
   JWT_SECRET=sua-chave-secreta-minimo-32-caracteres
   CORS_ORIGINS=https://seu-frontend.com
   ```

7. **Deploy**! DigitalOcean fará o build e deploy

---

## 6️⃣ Deploy com Docker (Auto-hospedado)

### Se você tem um servidor próprio (VPS):

```bash
# 1. Instale Docker e Docker Compose no servidor
curl -fsSL https://get.docker.com | sh
sudo apt-get install docker-compose

# 2. Clone o repositório
git clone seu-repositorio.git
cd habit_quest_java_backend

# 3. Crie o arquivo .env
cp .env.example .env
nano .env  # Edite com suas configurações

# 4. Inicie os containers
docker-compose up -d

# 5. Verifique os logs
docker-compose logs -f

# 6. Acesse: http://seu-servidor:8080/api
```

### Configure Nginx como Reverse Proxy:

```nginx
# /etc/nginx/sites-available/habitquest

server {
    listen 80;
    server_name api.seudominio.com;

    location / {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
```

```bash
# Ative o site
sudo ln -s /etc/nginx/sites-available/habitquest /etc/nginx/sites-enabled/
sudo nginx -t
sudo systemctl reload nginx

# Configure SSL com Let's Encrypt
sudo apt-get install certbot python3-certbot-nginx
sudo certbot --nginx -d api.seudominio.com
```

---

## ✅ Checklist Pós-Deploy

Após fazer deploy em qualquer plataforma:

- [ ] A aplicação está acessível pela URL
- [ ] Endpoint de health check responde: `GET /api/actuator/health`
- [ ] Login funciona: `POST /api/auth/login`
- [ ] Banco de dados está conectado
- [ ] Usuários de seed foram criados
- [ ] CORS está configurado corretamente
- [ ] Frontend consegue se comunicar com o backend

### Teste rápido com cURL:

```bash
# Substitua pela sua URL de deploy
export API_URL="https://sua-api.herokuapp.com/api"

# Teste de login
curl -X POST $API_URL/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"joao@test.com","password":"senha123"}'

# Se retornar um token, está funcionando! ✅
```

---

## 🔧 Troubleshooting Geral

### Erro: "Failed to connect to database"

**Solução**: Verifique se as variáveis `DATABASE_URL`, `DATABASE_USERNAME` e `DATABASE_PASSWORD` estão corretas.

### Erro: "CORS policy blocked"

**Solução**: Adicione a URL do frontend em `CORS_ORIGINS`:
```
CORS_ORIGINS=https://seu-frontend.com,http://localhost:3000
```

### Erro: "JWT signature does not match"

**Solução**: Certifique-se de que `JWT_SECRET` tem pelo menos 32 caracteres e é o mesmo em todos os ambientes.

### Aplicação está lenta

**Soluções**:
- Aumente o tier do banco de dados
- Configure um pool de conexões maior no `application.yml`
- Adicione índices nas tabelas mais consultadas

---

## 📊 Monitoramento

### Heroku:

```bash
# Ver métricas
heroku ps -a habit-quest-backend

# Ver uso de recursos
heroku logs --tail -a habit-quest-backend | grep -i error
```

### Railway:

- Acesse o painel → **Metrics**
- Visualize CPU, memória e rede em tempo real

### AWS:

- Use **CloudWatch** para monitorar métricas
- Configure alarmes para alto uso de CPU/memória

---

## 🎉 Sucesso!

Se você chegou até aqui, seu backend Java está no ar! 🚀

**URL do Backend**: `https://sua-api.plataforma.com/api`

**Próximo Passo**: [Conecte o frontend Next.js ao backend](README.md#conectando-o-frontend-nextjs)

---

## 📧 Suporte

Encontrou algum problema? Abra uma issue no GitHub ou entre em contato.
