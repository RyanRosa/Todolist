# CRUD API em Java com Spring Boot #
[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](https://opensource.org/license/mit/)


Este projeto é uma API RESTful simples desenvolvida em Java com o framework Spring Boot. Seu principal objetivo é demonstrar as operações básicas de CRUD.

---

## Tecnologias Utilizadas ##
| Tecnologia        | Descrição                                             |
| :---------------- | :---------------------------------------------------- |
| Java	            | Linguagem de programação principal.                   |
| Spring Boot   	| Framework para facilitar o desenvolvimento da API.    |
| Spring Data JPA	| Utilizado para acesso e persistência de dados (CRUD). |
| MySQL	            | Banco de dados para armazenar as informações.         |
| Maven	            | Gerenciador de dependências.                          |

---

## Pré-requisitos ##
Antes de executar o projeto, certifique-se de ter o seguinte instalado em sua máquina:

* Java Development Kit (JDK) 23+.
* Maven.
* Uma IDE como IntelliJ IDEA ou Eclipse.
* MySQL

---

## Como Executar o Projeto

### 1. Clonar o Repositório

```sh
git clone https://github.com/RyanRosa/CRUD.git
```

### 2. Configuração do Banco de Dados

```sh
CREATE DATABASE nomeDoBanco;

CREATE TABLE user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255),
    nickname VARCHAR(255)
);
```

### Ajuste o arquivo de configuração:

Edite o arquivo src/main/resources/application.properties com as credenciais do seu banco de dados.

Exemplo para MySQL:

```sh
spring.datasource.url=jdbc:mysql://localhost:3306/nomeDoBanco
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```
### 3. Compilar e Executar

Você pode iniciar o projeto importando em sua IDE, encontre a classe principal (todoApplication.java) e execute-a.

---

A API estará rodando em localhost:8080.

Acesse http://localhost:8080/swagger-ui/index.html para ter acesso a documentação do projeto.

---

## Endpoints da API
Esta API expõe os seguintes endpoints para a gestão do recurso User:

| Método    | HTTP	        | Descrição                  |
| :-------- | :------------ | :------------------------- |
| POST	    | /users  	    | Cria um novo usuário.      |
| GET	    | /users		| Lista todos os usuários.   |
| GET	    | /users/{id}   | Busca um usuário por ID.   |
| PUT       | /users/{id}   | Atualiza um usuário por ID.|
| DELETE	| /users/{id}	| Remove um usuário por ID.  |

### Exemplo de Uso (CRUD)

| Operação          | Requisição	                | Corpo da Requisição (JSON)              |
| :---------------- | :---------------------------- | :-------------------------------------- |
| CREATE (POST)     | http://localhost:8080/users   | {"name": "isabella", "nickname": "zizi"} |
| READ ALL (GET)    | http://localhost:8080/users	| (Nenhum)                                |
| READ ONE (GET)	| http://localhost:8080/users/1	| (Nenhum)                                |
| UPDATE (PUT)      | http://localhost:8080/users/1	| {"nome": "camila", "nickname": "cami"}  |
| DELETE (DELETE)   | http://localhost:8080/users/1 | (Nenhum)                                |


---

## Detalhes da Implementação

**Modelo de Dados:** A entidade principal está definida na classe User.java.

**Camada de Persistência:** A interface UserRepository.java estende JpaRepository, fornecendo os métodos CRUD prontos.

**Lógica de Negócio:** A classe UserService.java é responsável pela lógica de manipulação e validação dos dados.

**Controller:** A classe UserController.java mapeia as requisições HTTP para os métodos do serviço.
