# Encurtador de URL - API REST 🔗

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen)
![Docker](https://img.shields.io/badge/Docker-blue)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-informational)
![Redis](https://img.shields.io/badge/Redis-critical)

## 📜 Sobre o Projeto

Este projeto consiste em uma API REST robusta para encurtamento de URLs, desenvolvida com as tecnologias mais modernas do ecossistema Java e Spring. A aplicação permite a criação, redirecionamento, deleção e geração de QR Codes para URLs curtas, com foco em alta performance, boas práticas de desenvolvimento e observabilidade.


## ✨ Funcionalidades

- **Encurtamento de URL:** Cria um código alfanumérico único de 6 caracteres para qualquer URL longa.
- **Redirecionamento Rápido:** Redireciona um código curto para sua URL original correspondente.
- **Deleção de URL:** Permite a remoção de um link encurtado do sistema.
- **Geração de QR Code:** Gera uma imagem PNG de um QR Code para qualquer URL encurtada.
- **Cache de Alta Performance:** Utiliza Redis para cachear os redirecionamentos, reduzindo drasticamente a carga no banco de dados e o tempo de resposta.
- **Invalidação de Cache:** Remove automaticamente a entrada do cache quando uma URL é deletada.
- **Documentação Interativa:** A API é totalmente documentada com Swagger (OpenAPI 3), permitindo a exploração e o teste dos endpoints diretamente pelo navegador.
- **Observabilidade:** Expõe endpoints de gerenciamento via Spring Boot Actuator para monitoramento de saúde (`/health`) e métricas (`/metrics`).

## 🛠️ Tecnologias Utilizadas

A aplicação foi construída utilizando um stack moderno e amplamente adotado no mercado:

- **Backend:**
    - Java 17
    - Spring Boot 3
    - Spring Web
    - Spring Data JPA
- **Persistência de Dados:**
    - PostgreSQL (Banco de Dados Primário)
    - Redis (Cache)
- **DevOps & Ferramentas:**
    - Docker & Docker Compose (Gerenciamento de Ambiente)
    - Maven (Gerenciador de Dependências)
    - Spring Boot Actuator (Observabilidade)
- **APIs & Documentação:**
    - API RESTful
    - Springdoc-OpenAPI (Swagger UI)
- **Bibliotecas Principais:**
    - Lombok
    - ZXing ("Zebra Crossing") para geração de QR Code

## 🚀 Como Executar o Projeto

Para rodar este projeto localmente, você precisará ter as seguintes ferramentas instaladas:

### Pré-requisitos
- JDK 17 ou superior
- Maven 3.8+
- Docker
- Docker Desktop

### Passo a Passo

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/seu-usuario/encurtador-url.git](https://github.com/seu-usuario/encurtador-url.git)
    ```

2.  **Navegue até a pasta do projeto:**
    ```bash
    cd encurtador-url
    ```

3.  **Inicie o ambiente Docker:**
    Este comando irá iniciar os containers do PostgreSQL e do Redis em segundo plano.
    ```bash
    docker-compose up -d
    ```

4.  **Execute a Aplicação Spring Boot:**
    Você pode rodar a aplicação de duas maneiras:

    * **Opção A (Via IDE):**
      Abra o projeto na sua IDE de preferência (IntelliJ, VS Code, etc.) e execute a classe principal `EncurtadorUrlApplication.java`.

    * **Opção B (Via Maven no terminal):**
        ```bash
        mvn spring-boot:run
        ```

### Verificação

Após a inicialização, a aplicação estará disponível em `http://localhost:8080`.

- **Documentação da API:** Acesse [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html) para explorar e testar todos os endpoints.
- **Verificação de Saúde:** Acesse [http://localhost:8080/actuator/health](http://localhost:8080/actuator/health) para verificar se a aplicação e suas conexões com o banco de dados e o Redis estão funcionando.

## 🕹️ Endpoints da API

A API expõe os seguintes endpoints principais:

| Método HTTP | Path                  | Descrição                                 |
|-------------|-----------------------|-------------------------------------------|
| `POST`      | `/shorten`            | Cria uma nova URL curta.                    |
| `GET`       | `/{shortCode}`        | Redireciona para a URL original.            |
| `DELETE`    | `/{shortCode}`        | Deleta uma URL curta existente.             |
| `GET`       | `/{shortCode}/qrcode` | Gera e retorna a imagem de um QR Code. |

---
