# 🥟 Baozi Store API

API REST desenvolvida como atividade prática da disciplina de **Desenvolvimento Web Back-End**, utilizando Java e Spring Boot.

O projeto tem como objetivo informatizar o controle de uma pequena loja de pão chinês, permitindo o gerenciamento de clientes, produtos e pedidos.

## 🚀 Tecnologias utilizadas

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman

## 📦 Funcionalidades

- Cadastro, consulta, listagem e exclusão de clientes.
- Cadastro, consulta, listagem e exclusão de produtos.
- Registro, consulta, listagem e exclusão de pedidos.

## 🗂️ Entidades

**Cliente,**
**Produto,**
**Pedido,**

## 🔗 Endpoints da API

| Método | Endpoint | Funcionalidade |
|---|---|---|
| POST | `/clientes` | Cadastrar cliente |
| GET | `/clientes` | Listar clientes |
| GET | `/clientes/{id}` | Buscar cliente |
| DELETE | `/clientes/{id}` | Excluir cliente |
| POST | `/produtos` | Cadastrar produto |
| GET | `/produtos` | Listar produtos |
| GET | `/produtos/{id}` | Buscar produto |
| DELETE | `/produtos/{id}` | Excluir produto |
| POST | `/pedidos` | Registrar pedido |
| GET | `/pedidos` | Listar pedidos |
| GET | `/pedidos/{id}` | Buscar pedido |
| DELETE | `/pedidos/{id}` | Excluir pedido |


## ⚙️ Como executar o projeto

1. Clone este repositório.
2. Abra o projeto em uma IDE compatível com Java.
3. Configure a conexão com o banco de dados MySQL no arquivo `application.properties`.
4. Execute a aplicação Spring Boot.
5. Utilize o Postman para testar os endpoints da API.

## 🧪 Testes

Os endpoints foram desenvolvidos para serem testados utilizando o Postman, com requisições HTTP e respostas em JSON.

## 👨‍💻 Autor

Desenvolvido por **Marcos Vinícius** como atividade acadêmica da disciplina de Desenvolvimento Web Back-End.
