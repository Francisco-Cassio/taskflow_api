# Taskflow API

API REST para gerenciamento de projetos e tarefas, desenvolvida como projeto prático de backend com foco em boas práticas de arquitetura em camadas, versionamento de banco de dados, autenticação e testes automatizados.

## Tecnologias
- Java 21
- Spring Boot 4
- PostgreSQL
- Docker
- Spring Security + JWT
- Flyway

## Entidades
- **Usuário:** nome, e-mail, senha (autenticação com JWT)
- **Projeto:** título, descrição, pertence a um Usuário
- **Tarefa:** título, status (A_FAZER, EM_ANDAMENTO, CONCLUIDA), prioridade, data limite, pertence a um Projeto