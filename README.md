# ☕ Explorando Padrões de Projetos na Prática com Java

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.5-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Swagger](https://img.shields.io/badge/Swagger-OpenAPI_3-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)](https://swagger.io/)

## 📋 Sobre o Projeto

Este repositório contém as implementações desenvolvidas durante o laboratório **"Explorando Padrões de Projetos na Prática com Java"**. O objetivo principal é demonstrar como os clássicos **Design Patterns (GoF)** são abstraídos, simplificados e aplicados de forma nativa e elegante utilizando o ecossistema **Spring Framework**.

A aplicação consiste em uma API RESTful profissional para gerenciamento de clientes, integrada dinamicamente com o serviço externo **ViaCEP** para preenchimento automático de endereços e totalmente documentada com **Swagger (OpenAPI)**.

---

## 🧠 Padrões de Projeto Explorados

O projeto coloca em prática três padrões fundamentais da engenharia de software:

* **Singleton (`@Bean` e `@Autowired`):**
  Garante que uma classe tenha apenas uma instância e fornece um ponto global de acesso a ela. No Spring, todos os componentes gerenciados pelo container de Inversão de Controle (IoC) seguem o escopo Singleton por padrão.

* **Strategy / Repository (`@Service` e `@Repository`):**
  Permite definir uma família de algoritmos, encapsular cada um deles e torná-los intercambiáveis. Aplicado na camada de regras de negócio (`ClienteService` e sua implementação `ClienteServiceImpl`) e na abstração de acesso a dados com **Spring Data JPA**.

* **Facade (API REST & Integração ViaCEP):**
  Fornece uma interface unificada e simplificada para um conjunto de interfaces em um subsistema. A camada de serviço (`salvarClienteComCep`) atua como uma fachada que oculta a complexidade de consultar uma API externa (ViaCEP via **OpenFeign**), validar se o endereço já existe no banco em memória e persistir o cliente.

---

## 🏗️ Estrutura do Projeto

```text
src/main/java/one/digitalinnovation/gof/
├── Application.java                      # Classe principal com @EnableFeignClients
├── controller/
│   └── ClienteRestController.java        # Endpoints REST documentados com Swagger
├── model/
│   ├── Cliente.java                      # Entidade Cliente
│   ├── ClienteRepository.java            # Repositório JPA (Strategy)
│   ├── Endereco.java                     # Entidade Endereco (mapeada do ViaCEP)
│   └── EnderecoRepository.java           # Repositório JPA (Strategy)
└── service/
    ├── ClienteService.java               # Interface de negócio (Strategy)
    ├── ViaCepService.java                # Client HTTP declarativo (OpenFeign)
    └── impl/
        └── ClienteServiceImpl.java       # Implementação (Singleton, Strategy e Facade)
```

---

## 🛠️ Tecnologias Utilizadas

* **Java 17+**
* **Spring Boot 3.2.5** (Web, Data JPA)
* **Spring Cloud OpenFeign** (Consumo declarativo da API REST do ViaCEP)
* **H2 Database** (Banco de dados relacional em memória para testes rápidos)
* **SpringDoc OpenAPI / Swagger UI** (Documentação interativa da API)
* **Maven** (Gerenciamento de dependências e build)

---

## 🚀 Como Executar o Projeto

### Pré-requisitos

* JDK 17 ou superior instalado.
* Maven 3.8+ (ou utilize o wrapper `./mvnw` incluso no projeto).

### Passo a passo

1. **Clone o repositório:**
   ```bash
   git clone https://github.com/seu-usuario/lab-padroes-projeto-spring.git
   cd lab-padroes-projeto-spring
   ```

2. **Compile e execute a aplicação:**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Acesse a aplicação:**
   * **API Base:** `http://localhost:8080/clientes`
   * **Swagger UI:** `http://localhost:8080/swagger-ui.html`
   * **Console H2:** `http://localhost:8080/h2-console` *(JDBC URL: `jdbc:h2:mem:testdb` | User: `sa` | Password: vazio)*

---

## 📖 Documentação da API (Swagger)

A API conta com interface interativa gerada pelo **Swagger UI**, permitindo testar todos os endpoints diretamente pelo navegador sem a necessidade de ferramentas externas.

### Principais Endpoints (`Clientes`)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `GET` | `/clientes` | Retorna todos os clientes cadastrados. |
| `GET` | `/clientes/{id}` | Busca um cliente específico pelo seu ID. |
| `POST` | `/clientes` | Cadastra um novo cliente (consulta o CEP automaticamente via ViaCEP). |
| `PUT` | `/clientes/{id}` | Atualiza os dados e o endereço de um cliente existente. |
| `DELETE` | `/clientes/{id}` | Remove um cliente da base de dados. |

---

## 🌐 Integração com ViaCEP

Ao realizar uma requisição `POST` ou `PUT` enviando apenas o **nome** e o **CEP** do cliente, o sistema aciona o client **OpenFeign** (`ViaCepService`) para buscar os dados completos do endereço diretamente na base oficial do [ViaCEP](https://viacep.com.br/).

### Exemplo de Payload (`POST /clientes`)

```json
{
  "nome": "João da Silva",
  "endereco": {
    "cep": "01001-000"
  }
}
```

### Exemplo de Resposta (`200 OK`)

```json
{
  "id": 1,
  "nome": "João da Silva",
  "endereco": {
    "cep": "01001-000",
    "logradouro": "Praça da Sé",
    "complemento": "lado ímpar",
    "bairro": "Sé",
    "localidade": "São Paulo",
    "uf": "SP",
    "ibge": "3550308",
    "gia": "1004",
    "ddd": "11",
    "siafi": "7107"
  }
}
```

---

## 🤝 Contribuição

Contribuições, issues e sugestões são sempre bem-vindas! Sinta-se à vontade para abrir um *Pull Request* ou relatar algum problema na aba de *Issues*.

## 📝 Licença

Este projeto foi desenvolvido para fins de estudo e portfólio, baseado nos conteúdos da **Digital Innovation One (DIO)**.