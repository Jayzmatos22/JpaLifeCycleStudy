# 📚 Jpa Spring Boot - Persistência de Dados com JPA & Docker

<div align="center">

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/postgres-%23316192.svg?style=for-the-badge&logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/docker-%230db7ed.svg?style=for-the-badge&logo=docker&logoColor=white)
![JUnit5](https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000.svg?style=for-the-badge&logo=intellij-idea&logoColor=white)

</div>

## 🎯 Sobre o Projeto

Este projeto é um laboratório de estudos focado em **JPA (Java Persistence API)** e **Spring Data JPA**. O objetivo foi aprofundar conhecimentos em mapeamento objeto-relacional, ciclos de vida de entidades, gerenciamento de transações e containerização de infraestrutura.

### 🧠 Principais Conceitos Explorados:
- **Ciclo de Vida da Entidade:** Estados *Managed, Detached, Transient e Removed*.
- **Transacionalidade:** Uso do `@Transactional`, Rollbacks automáticos em testes e Dirty Checking.
- **Relacionamentos:** Mapeamento `@OneToMany` e `@ManyToOne` com estratégias de Fetch (Lazy vs Eager).
- **Infraestrutura as Code:** Orquestração de ambiente de banco de dados e interface administrativa via Docker Compose.

---

## 🛠️ Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 4.0.5**
- **Spring Data JPA / Hibernate**
- **PostgreSQL** (Banco de dados relacional)
- **Docker & Docker Compose** (Containerização)
- **pgAdmin 4** (Gerenciamento de banco via Web)
- **JUnit 5** (Testes de integração)

---

## 🐳 Como Subir a Infraestrutura (Docker)
Este projeto utiliza **Docker Compose** para garantir que o banco de dados e a interface de gerenciamento sejam idênticos em qualquer máquina.

1.  Certifique-se de que o Docker está rodando.
2.  Na raiz do projeto, execute o comando:
    ```bash
    docker-compose up -d
    ```
3.  Isso iniciará dois containers:
    * `study-postgres`: O banco de dados na porta `5432`.
    * `pgadmin4`: Interface web na porta `5050`.

---

## 🐘 Acessando o Banco de Dados (pgAdmin)
Para visualizar as tabelas e dados:
1.  Acesse `http://localhost:5050`.
2.  **Login:** `admin@admin.com` (conforme definido no docker-compose.yml).
3.  **Senha:** `admin`.
4.  **Conectar ao Servidor:**
    * **Host Name:** `study-postgres` (Rede interna do Docker).
    * **Porta:** `5432`.
    * **Username/Password:** `postgres` / `postgres`.

---

## 🚀 Como Executar a Aplicação
Após subir o banco no Docker, você pode rodar o projeto via IntelliJ ou terminal:

```bash
# Repositório
Clone: https://github.com/Jayzmatos22/JpaLifeCycleStudy
# Rodando via Maven Wrapper
./mvnw spring-boot:run
```


## 📂Estrutura
```text
jpaSpring/
├── docker-compose.yml
├── pom.xml
├── .gitignore
├── README.md
├── docs/                      # Scripts de consulta e referência
│   ├── comandosSQL.txt
│   └── comandosDocker.txt
└── src/
    ├── main/
    │   ├── java/estudos/jpaEstudos/jpaSpring/
    │   │   ├── Application.java
    │   │   ├── config/         # Configuração de Pool HikariCP
    │   │   │   └── DatabaseConfiguration.java
    │   │   ├── model/          # Entidades e Domínio
    │   │   │   ├── Autor.java
    │   │   │   ├── Livro.java
    │   │   │   └── GeneroLivro.java
    │   │   ├── repository/     # Interfaces JPA e Queries Customizadas
    │   │   │   ├── AutorRepository.java
    │   │   │   └── LivroRepository.java
    │   │   └── service/        # Lógica de Negócio e Transações
    │   │       └── TransacaoService.java
    │   └── resources/
    │       └── application.yml
    └── test/
        └── java/estudos/jpaEstudos/jpaSpring/repository/
            ├── AutorRepositoryTest.java
            ├── LivroRepositoryTest.java
            └── TransacoesTest.java