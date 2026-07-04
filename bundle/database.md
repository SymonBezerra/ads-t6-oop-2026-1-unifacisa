---
type: Agent Guideline
description: Agentic descriptions for implementing the database
---

# Turma6 OOP Application
## Database

These are the guidelines for implementing the database backend for the Library Management application.

The database shall be a MySQL Docker container, in a `docker-compose.yml` file.

### Entities

The following entities must be implemented, with their according types:

- `books` → represents a book within the library
    + `id INT(11)`, primary key, auto increment
    + `name VARCHAR(255)`
    + `isbn INT(13)`

- `users` → represents a user/reader from the library
    + `id INT(11)`, primary key, auto increment
    + `name VARCHAR(255)`
    + `status ENUM('REGULAR', 'PENDING')`

- `users_books` → represents the books taken from the library by the user (*ManyToMany* relationship)
    + `id INT(11)`, primary key, auto increment
    + `created_at TIMESTAMP`
    + `book_id INT(11)` → foreign key to `books.id`
    + `user_id INT(11)` → foreign key to `users.id`

## Implementation

- SQL must be auto generated using Spring Data JPA (alterations needed in `application.yml`)
- Database is **MySQL 8.4**