# cadastro-pessoas

API REST em Java para cadastro e gerenciamento de pessoas, contatos e endereços, com PostgreSQL, Spring Data JPA/Hibernate e controle de versão de schema via Liquibase.

## Tecnologias

- Java 21
- Spring Boot 3.4.1 (Web, Data JPA e Validation)
- PostgreSQL
- Liquibase
- Lombok
- Maven

## Banco de dados e migrations

O schema do banco `cadastro_db` é gerenciado pelo Liquibase em `src/main/resources/db/changelog/` (`db.changelog-master.yaml`), com `spring.jpa.hibernate.ddl-auto=validate` para garantir que o Hibernate apenas valide o mapeamento das entidades sem alterar a estrutura das tabelas:

- `001-create-pessoas.sql`: cria a tabela `pessoas`
- `002-create-contatos.sql`: cria a tabela `contatos` (`id`, `tipo` restrito a `EMAIL` e `PHONE`, `valor` e `pessoa_id` em relacionamento `1:N` com `pessoas`)
- `003-create-endereco.sql`: cria a tabela `enderecos` (`id`, `cep`, `rua`, `numero`, `cidade` e `pessoa_id` único em relacionamento `1:1` com `pessoas`)

As três tabelas permanecem com estrutura fixa, sendo manipuladas pela aplicação Java para inserção, consulta, atualização e remoção de registros.

## Diagrama UML

![Diagrama UML do projeto cadastro-pessoas](docs/uml-diagrama.jpg)

## Configuração local

1. Suba uma instância do PostgreSQL acessível em `localhost:5434` com o banco `cadastro_db` e credenciais configuradas em `src/main/resources/application.properties` (`postgres` / `postgres`).
2. Clone o repositório:
   ```bash
   git clone https://github.com/EdisonFMoreira/cadastro-pessoas
   ```
3. Abra o projeto no IntelliJ IDEA, aguarde o carregamento do Maven e execute a classe principal (`@SpringBootApplication`) para que o Liquibase aplique os changesets automaticamente.
