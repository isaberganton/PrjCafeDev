#  Cafeteria Java & Coffee - API System

Sistema de gerenciamento de pedidos de cafeteria desenvolvido para a disciplina de Desenvolvimento Web. O projeto integra um front-end dinâmico com um back-end robusto em Spring Boot.

---

##  Como Executar e Testar

### 1. Documentação Interativa (Swagger)
A API utiliza **SpringDoc OpenAPI** para permitir o teste em tempo real de todos os endpoints sem necessidade de ferramentas externas como Postman.

* **URL de acesso:** `http://localhost:8080/swagger-ui/index.html`
* **Funcionalidades:**
    * **Testar Endpoints:** Clique em "Try it out" em qualquer rota para realizar requisições (POST, GET, DELETE).
    * **Modelos de Dados:** No rodapé do Swagger, veja a seção **Schemas** para entender a estrutura exata de campos obrigatórios e tipos de dados.

---

##  Arquitetura do Projeto

O sistema foi construído seguindo a arquitetura de camadas para garantir a separação de responsabilidades:

* **View (Front-end):** Interface Single-Page Application (SPA) construída em **HTML5**, **CSS3** e **JavaScript (ES6+)**. Comunica-se com o servidor via API REST.
* **Controller (REST API):** Localizado no pacote `com.example.demo.controllers`. Gerencia as rotas HTTP e valida as entradas.
* **Model (Entities):** Representa as tabelas do banco de dados MySQL via Hibernate/JPA.
* **Service (Negócio):** Camada intermediária que processa a lógica de negócio antes de persistir os dados.

---

##  Design Patterns (Padrões de Projeto)

Foram implementados os seguintes padrões para garantir a escalabilidade do sistema:

### 1. DTO Pattern (Data Transfer Object)
* **Localização:** Pacote `com.example.demo.DTO`.
* **Uso:** Implementado através de classes como `ClienteResponseDTO`.
* **Explicação:** Este padrão é usado para transferir apenas os dados necessários entre o servidor e o cliente, evitando a exposição desnecessária das entidades do banco de dados e prevenindo recursividade infinita no JSON.

### 2. Service Layer Pattern
* **Localização:** Pacote `com.example.demo.servicies`.
* **Uso:** Classes `ClienteService` e `PedidoService`.
* **Explicação:** Centraliza toda a lógica de negócio. O Controller apenas recebe a requisição e chama o Service, que decide como os dados devem ser processados antes