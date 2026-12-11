# MenuHub

## Descrição do projeto

Este projeto faz parte do **Tech Challenge** da pós-graduação (**Postech**) de **Arquitetura e Desenvolvimento em Java** da **FIAP**.

O nome do projeto é **MenuHub**:

* **Menu:** faz menção ao cardápio do restaurante;
* **Hub:** refere-se ao fato de reunir o cardápio de vários restaurantes em um mesmo lugar.

O objetivo da aplicação é oferecer uma solução completa para restaurantes, permitindo que gerenciem suas operações enquanto os clientes podem consultar informações dos estabelecimentos, deixar avaliações e fazer pedidos online.

---

## Stack utilizada

Para o desenvolvimento da solução, foram utilizadas as seguintes tecnologias:

* **Java**
* **Spring** (Spring Boot)
* **PostgreSQL**
* **Docker** (Docker Compose)

> **IDE utilizada no desenvolvimento:** IntelliJ IDEA.

---

## Pré-requisitos

Para executar e testar o projeto localmente, é necessário ter instalado:

* [Git](https://git-scm.com/)
* [Docker Desktop](https://www.docker.com/products/docker-desktop/)
* Uma ferramenta para envio de requisições HTTP (como [Postman](https://www.postman.com/) ou Insomnia)
* **Opcional (caso deseje rodar ou editar o código fora do Docker):** JDK 21, PostgreSQL e uma IDE de sua preferência (IntelliJ IDEA, Eclipse, VS Code, etc.).

---

## Passo a passo para executar a aplicação

1. Após clonar o repositório, crie um arquivo `.env` na raiz do projeto baseando-se no arquivo `.env.example`. O `.env.example` possui a seguinte estrutura:

```env
# Configuração do PostgreSQL
POSTGRES_DB=menuhub
POSTGRES_USER=postgres
POSTGRES_PASSWORD=changeme
DB_PORT=5432
TZ=America/Sao_Paulo

# Configuração do Spring Boot
API_PORT=8080
SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/menuhub
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=changeme
```

2. Altere as variáveis de ambiente `POSTGRES_PASSWORD` (usada para configurar o banco de dados) e `SPRING_DATASOURCE_PASSWORD` (usada para a conexão da aplicação com o banco) com uma senha de sua preferência. **É importante que ambas tenham exatamente a mesma senha.**

3. Abra o **Docker Desktop** e aguarde o serviço inicializar.

4. Na raiz do projeto, execute o comando abaixo no terminal:

```bash
docker compose up -d --build
```

**Entendendo o comando:**

* `docker compose up`: cria a rede, os volumes e os containers definidos no `docker-compose.yml` e inicia os serviços;
* `-d`: executa os containers em segundo plano (*detached mode*), liberando o terminal;
* `--build`: reconstrói as imagens antes de iniciar os containers para incluir alterações recentes no código ou no `Dockerfile`.

5. Após a finalização, a aplicação estará pronta para uso na URL base: `http://localhost:8080`

---

## Documentação dos endpoints da aplicação

Com a aplicação em execução, a documentação interativa dos endpoints (Swagger UI) pode ser consultada através da seguinte URL:

* **Swagger UI:** http://localhost:8080/swagger-ui.html

---

## Desenvolvedor

* **Valdir dos Santos Junior**