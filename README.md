# 🔍 Sistema de Busca de Usuário

Exercício prático de **Programação Orientada a Objetos (POO)** em Java, simulando a busca de usuários em memória com tratamento de ausência via `Optional` e separação de responsabilidades em camadas Repository e Service.

## 📚 Conceitos Praticados

- **Optional** — retorno seguro sem `null` nos métodos de busca
- **`map` / `orElse`** — transformação e valor padrão com Optional
- **Repository** — camada de acesso a dados isolada
- **Service** — camada de regras de negócio e orquestração
- **Injeção de Dependência** — `UserService` recebe `UserRepository` pelo construtor
- **Validações no construtor** — objeto sempre válido com `IllegalArgumentException`
- **`try/catch`** — captura de exceções específicas no fluxo principal

## 🗂️ Estrutura do Projeto

```
src/
└── main/
    └── java/
        └── br/dev/guisleri/
            ├── cli/
            │   └── Main.java
            ├── model/
            │   └── User.java
            ├── repository/
            │   └── UserRepository.java
            └── service/
                └── UserService.java
```

## 🏗️ Modelagem

### `User`
Classe de modelo com validações aplicadas no construtor.

| Regra | Exceção |
|---|---|
| Id negativo | `IllegalArgumentException` |
| Nome nulo ou vazio | `IllegalArgumentException` |
| Email nulo ou vazio | `IllegalArgumentException` |

---

### `UserRepository`
Camada de acesso a dados — mantém uma lista de usuários em memória e expõe métodos de busca.

| Método | Retorno |
|---|---|
| `findById(int id)` | `Optional<User>` |
| `findByEmail(String email)` | `Optional<User>` |

---

### `UserService`
Camada de negócio — decide o que fazer com o resultado do repository.

| Método | Descrição |
|---|---|
| `viewUser(int id)` | Retorna os dados do usuário ou `"User not found!"` |
| `getName(int id)` | Retorna o nome do usuário ou `"Unknown!"` |

## ▶️ Como Executar

### Pré-requisitos

- Java 25+
- Maven 3.8+

### Rodando o projeto

```bash
git clone https://github.com/guisleri/sistema-busca-usuario.git
cd sistema-busca-usuario

mvn compile exec:java -Dexec.mainClass="br.dev.guisleri.cli.Main"
```

## 🖨️ Exemplo de Saída

```
ID: 1 | Nome: Guisleri | Email: guisleri@dev.com
User not found!
Email cannot be null or blank!
Id cannot be negative!
```

## 🛠️ Tecnologias

![Java](https://img.shields.io/badge/Java-25-orange?style=flat&logo=java)
![Maven](https://img.shields.io/badge/Maven-3.8+-blue?style=flat&logo=apachemaven)
