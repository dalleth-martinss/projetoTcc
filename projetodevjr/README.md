# ProjetoDevJr

## 📋 Sobre o Projeto

Este é um projeto de aprendizado em desenvolvimento Java utilizando Spring Boot e MongoDB.\
O projeto está sendo desenvolvido seguindo o padrão arquitetural MVC (Model-View-Controller) e 
boas práticas de desenvolvimento.

## 🚀 Tecnologias Utilizadas

- **Java** - Linguagem de programação principal
- **Spring Boot** - Framework para desenvolvimento de aplicações Java
- **MongoDB** - Banco de dados NoSQL
- **Docker** - Containerização do banco MongoDB
- **Gradle** - Gerenciamento de dependências
- **IntelliJ IDEA** - IDE para desenvolvimento
- **DataGrip** - Ferramenta para gerenciamento de banco de dados
- **Postman** - Testes de API

## 🏗️ Arquitetura do Projeto

O projeto segue o padrão **MVC (Model-View-Controller)** com a seguinte estrutura:

```
src/main/java/com/projeto/devjr/projetodevjr/
├── api/          # Controllers (Camada de apresentação)
├── config/       # Configurações da aplicação
├── exception/    # Tratamento global de exceções
├── mapper/       # Conversão entre DTOs e Entities
├── model/        # Entidades do domínio
├── repository/   # Camada de acesso aos dados
└── services/     # Regras de negócio
```

### 📁 Descrição das Camadas

- **API (Controllers)**: Responsável por receber as requisições HTTP e retornar as respostas
- **Config**: Contém as configurações do Faker, criador de dados aleatorios caso falte algum na requisição etc.
- **Exception**: Tratamento centralizado de exceções da aplicação
- **Mapper**: Conversão entre objetos DTO e entidades do banco
- **Model**: Entidades que representam os dados do domínio
- **Repository**: Interface com o banco de dados MongoDB
- **Services**: Implementação das regras de negócio

## 🛠️ Pré-requisitos

Antes de executar o projeto, certifique-se de ter instalado:

- **Java 21**
- **Docker / Docker Compose**
- **Postman**
- **DataGrip** 
- **Git**

## 🔧 Configuração e Instalação

### 1. Clone o repositório
```bash
git clone http://gitlab.agibank-prd.in/henrique.cavicchioli/learning-guide-service.git
cd projetodevjr
```

### 2. Configuração do MongoDB com Docker
```bash
# Subir o MongoDB usando Docker Compose
docker-compose up -d mongodb
```
ou \
No gitBash tive que fazer `docker pull mongo`  primeiro porque nao tava indo somente com o comando abaixo
```
docker run -it --name mongodb -p 27017:27017 -e MONGO_INITDB_ROOT_USERNAME=admin -e MONGO_INITDB_ROOT_PASSWORD=suaSenha -d mongo
```
### 3. Configuração das variáveis de ambiente
Crie um arquivo na raiz do projeto `application.yml` configure as seguintes variáveis:

```yaml
spring:
   data:
      mongodb:
         host: localhost
         port: 27017
         username: admin
         password: sua senha
         authentication-database: admin
         database: devjr_db
         auto-index-creation: false
```

Crie um arquivo na raiz do projeto `docker-compose.yaml` configure as seguintes variáveis:
```yaml
services:
  mongodb:
    image: mongo
    container_name: mongo
    ports:
      - "27017:27017"
    restart: always
    environment:
      MONGO_INITDB_ROOT_USERNAME: admin
      MONGO_INITDB_ROOT_PASSWORD: sua senha
    volumes:
      - mongo_data:/data/db
volumes:
  mongo_data:

```

### 4. Executar a aplicação
```bash
# Gradle
./gradlew bootRun
```

A aplicação estará disponível em: `http://localhost:8080`

## 🐳 Docker

### Executar com Docker Compose
```bash
# Subir toda a aplicação (App + MongoDB)
docker-compose up -d

# Parar os serviços
docker-compose down
```
## 📡 Endpoints da API

> **Nota**: ⚠️Esta seção será atualizada conforme os endpoints forem implementados.

### Exemplo de endpoints implementados:
```
GET    /api/users          # Listar usuários
GET    /api/users/{id}     # Buscar usuário por ID
POST   /api/users          # Criar novo usuário
PUT    /api/users/{id}     # Atualizar usuário
DELETE /api/users/{id}     # Deletar usuário
```

## 🧪 Testes

### Executar testes
```bash
# Gradle
./gradlew test
```

### Testando com Postman
1. Importe a curl do Postman:
```
curl --location 'http://localhost:8080/api/users' \
--data-raw '{
   
    "name": null,
    "email": "abreuDeLima@email.com",
    "phone": "(11) 91234-5678",
    "cpf": "220.765.740-00",
    "birthDate": "2000-02-30",
    "gender": "FEMININO"
}'
```

2. Configure o ambiente (url) para `http://localhost:8080`
3. Execute os testes dos endpoints

## 📊 Banco de Dados

### MongoDB
- **Host**: localhost
- **Porta**: 27017
- **Database**: projetodevjr

### Conectar via DataGrip
1. Crie uma nova conexão MongoDB
2. Configure: `mongodb://localhost:27017/projetodevjr`
3. Teste a conexão

## 🤝 Como Contribuir

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feat/NumeroFeature`)
3. Commit suas mudanças (`git commit -m 'Add alguma nova Feature'`)
4. Push para a branch (`git push origin feat/NumeroFeature`)
5. Abra um Pull Request
 

## 🔄 Funcionalidades Implementadas

### Transações Financeiras
- Depósitos
  - Limite diário de R$ 20.000,00
  - Validação de valor positivo
- Saques
  - Limite diário de R$ 5.000,00
  - Validação de saldo suficiente
- Transferências entre contas
  - Validação de status das contas
  - Processamento em transação única

### Validações Implementadas
- Verificação de status da conta (deve estar ATIVA)
- Validação de saldo suficiente para operações de débito
- Controle de limites diários para depósitos e saques
- Validação de valores positivos para transações

### Tratamento de Exceções
O sistema possui um tratamento global de exceções (`GlobalExceptionHandler`) que lida com:

- `NotFoundException` - Recurso não encontrado
- `BalanceInvalidException` - Saldo insuficiente
- `LimitDailyForDepositException` - Limite diário de depósito excedido
- `LimitDailyForWithdrawException` - Limite diário de saque excedido
- `StatusNotFoundException` - Status da conta inválido
- `ValueInvalidException` - Valor de transação inválido
- Erros de validação de dados (Bean Validation)
- Erros de formato JSON
- Erros de parsing de data


### Transação

---

## 🔗 Links Úteis

- [Documentação Spring Boot](https://spring.io/projects/spring-boot)
- [MongoDB Documentation](https://docs.mongodb.com/)
- [Docker Documentation](https://docs.docker.com/)
- [Postman Learning Center](https://learning.postman.com/)

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.



---