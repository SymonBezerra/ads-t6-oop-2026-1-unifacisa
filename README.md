# Turma6 - Sistema de Biblioteca (Spring Boot MVC)

> Esta aplicação foi construída com ajuda do Codex (agente da IDE Cursor), utilizando a especificação *Open Knowledge Format*, cujos documentos se encontram no diretório [`bundle`](./bundle/).

Aplicacao MVC para gerenciamento de biblioteca com Spring Boot, Thymeleaf e MySQL.

## Requisitos

- Docker e Docker Compose
- (Opcional) JDK 21 completo no ambiente local, com `java` e `javac`

## Como rodar (recomendado)

Este modo evita problemas de JDK local incompleto, executando a aplicacao em container Maven com Java 21.

1. Suba o banco MySQL:

```bash
docker compose up -d
```

2. Execute a aplicacao:

```bash
docker run --rm -p 8080:8080 \
  --add-host=host.docker.internal:host-gateway \
  -e DB_URL=jdbc:mysql://host.docker.internal:3306/turma6 \
  -e DB_USER=turma6 \
  -e DB_PASSWORD=turma6 \
  -v "$PWD:/workspace" \
  -w /workspace \
  maven:3.9.9-eclipse-temurin-21 \
  mvn spring-boot:run
```

3. Acesse:

- [http://localhost:8080](http://localhost:8080)

## Como rodar localmente (sem Docker para a app)

Use este modo apenas se seu ambiente tiver JDK 21 completo (`javac` incluso).

1. Suba o banco:

```bash
docker compose up -d
```

2. Rode a aplicacao:

```bash
./mvnw spring-boot:run
```

3. Acesse:

- [http://localhost:8080](http://localhost:8080)

## Rotas principais

- `GET /books` - pagina de livros
- `POST /books` - cadastra livro
- `GET /users` - pagina de usuarios
- `POST /users` - cadastra usuario
- `GET /loans` - pagina de emprestimos
- `POST /loans` - registra emprestimo
- `POST /loans/{loanId}/checkin` - renova prazo por 30 dias
- `POST /loans/{loanId}/return` - devolve livro

## Parar o ambiente

Banco:

```bash
docker compose down
```

Se quiser remover o volume do banco:

```bash
docker compose down -v
```
