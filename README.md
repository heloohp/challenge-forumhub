# FórumHub API

API REST desenvolvida em **Java 17** com **Spring Boot** como parte do curso **Praticando Spring Framework: Challenge Fórum Hub**.

O projeto consiste na implementação de um sistema de fórum, permitindo o gerenciamento completo de tópicos, com persistência em banco de dados, validações e autenticação segura.

---

## 📌 Funcionalidades

- Cadastro de tópicos  
- Listagem de tópicos  
  - Paginação  
  - Filtro por curso  
- Detalhamento de tópico por ID  
- Atualização de tópico  
- Exclusão de tópico  
- Autenticação e autorização com **Spring Security** e **JWT**

---

## 🛠 Tecnologias Utilizadas

- Java 17  
- Spring Boot 4.0.1  
- Spring Data JPA  
- Spring Validation  
- Spring Security  
- Flyway Migration  
- MySQL  
- Lombok  
- JWT (Auth0)  
- Maven  

---

## 🗄 Banco de Dados

- MySQL  
- Migrations gerenciadas com **Flyway**  
- Tabela principal: `topicos`

---

## 🔗 Endpoints Principais

- `POST /topicos` – Cadastrar um novo tópico  
- `GET /topicos` – Listar tópicos (com paginação e filtro por curso)  
- `GET /topicos/{id}` – Detalhar um tópico específico  
- `PUT /topicos/{id}` – Atualizar um tópico  
- `DELETE /topicos/{id}` – Excluir um tópico  
- `POST /login` – Autenticação de usuário  

---

## ▶️ Execução do Projeto

1. Criar o banco de dados no MySQL  
2. Configurar o arquivo `application.properties`  
3. Executar a aplicação com o comando:

```bash
mvn spring-boot:run
```
---
## 📚 Observações

Este projeto tem fins educacionais e foi desenvolvido para praticar conceitos do Spring Framework, incluindo boas práticas de API REST, segurança, persistência de dados e versionamento de banco de dados.
