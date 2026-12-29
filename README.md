# Desafio Backend PicPay

API construída para resolução do desafio backend do picpay proposto no github: `https://github.com/PicPay/picpay-desafio-backend`

## 📋 Requisitos Mínimos
    Docker instalado e funcionando ou
    JDK 21, Maven 3.9.x ou superior e PostgreSQL instalado

## ⚙️ Aplicação - Como rodar
    Faça o clone desse repositório ou baixe a versão zip e descompacte
    Abra o terminal na aplicação
    Crie o arquivo .env a partir do exemplo: cp .env.example .env
    Caso possua docker instalado, digite o comando: docker compose up
    Caso possua JDK 21, Maven 3.9.x e PostgreSQL, vá até o caminho src/main/java/com.omar.desafio_backend/DesafioBackendApplication.java e rode a aplicação
    A aplicação está no ar! http://localhost:8080

## 🔐 Variáveis de ambiente

Os valores são lidos do arquivo `.env`, que não deve ser enviado para o repositório. Sem as variáveis obrigatórias, o Docker Compose não sobe.

| Variável | Descrição | Padrão |
|---|---|---|
| `DB_USERNAME` | Usuário do PostgreSQL | obrigatória |
| `DB_PASSWORD` | Senha do PostgreSQL | obrigatória |
| `DB_URL` | URL JDBC do PostgreSQL (sem Docker) | `jdbc:postgresql://localhost:5432/desafio-db` |
| `AUTHORIZE_CLIENT_URL` | Serviço autorizador (sem Docker) | `https://util.devi.tools/api/v2/authorize` |
| `NOTIFY_CLIENT_URL` | Serviço de notificação (sem Docker) | `https://util.devi.tools/api/v1/notify` |

As credenciais do banco só são aplicadas na criação do volume. Para trocá-las depois, recrie o volume com `docker compose down -v`, o que apaga os dados.

## 📄  Documentação

A Api foi documentada utilizando Swagger e springdoc-openapi. Caso queira ter acesso a documentação, acesse o link: `http://localhost:8080/swagger-ui/index.html` com a aplicação funcionando.

## 🧪 Testes

A aplicação possui testes unitários das classes do tipo Service e Controller e testes de integração, caso queira rodá-los em sua máquina é necessário possuir Maven instalado na versão 3.9.x ou superior!

### 🧪 Testes unitários

Para rodar os testes unitários, siga o passo a passo abaixo:

    Abra o terminal no repositório
    Digite o comando: mvn test -Punit-tests

### 🧪 Testes de integração

Para rodar os testes de integração, há um requisito extra necessário: Possuir docker instalado e funcionando.

Caso atenda a todos os requisitos, siga o passo a passo abaixo:
    
    Abra o terminal no repositório
    Digite o comando: mvn test -Pintegration-tests

### 🧪 Todos os testes

Também é possível rodar todos os testes (unitários e de integração) ao  mesmo tempo caso queira. Para isso, é necessário atender tanto aos requisitos dos testes unitários quanto aos requisitos dos testes de integração.

Após atender a todos os requisitos, siga o passo a passo abaixo:

    Abra o terminal no repositório
    Digite o comando: mvn test -Pall-tests

### 🔎 Análise estática

    Abra o terminal no repositório
    Digite o comando: ./mvnw compile spotbugs:check

O SpotBugs e os testes também rodam no GitHub Actions em toda pull request.

## 💻 Tecnologias utilizadas

- Java 21
- Spring Boot e Spring JPA
- Docker
- Swagger
- Jib para imagem da aplicação
- SonarQube
- SpotBugs
- GitHub Actions
- JaCoCo
- JUnit
- Mockito
- WireMock
- Testcontainers
- Maven
- PostgreSQL
