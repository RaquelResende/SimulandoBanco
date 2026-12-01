# 🏦 Sistema Bancário em Java

## 📌 Sobre o projeto

Sistema bancário desenvolvido em Java com o objetivo de praticar lógica de programação e conceitos de Programação Orientada a Objetos (POO).

A aplicação simula operações bancárias, permitindo trabalhar com contas bancárias e contas correntes, incluindo operações financeiras e controle de limite.

## 🚀 Funcionalidades

- Identificação do titular da conta.
- Realização de pagamentos.
- Realização de saques.
- Realização de depósitos.
- Consulta de saldo.
- Controle de limite da conta corrente.
- Validação de valores e saldo disponível.
- Menu interativo no terminal.

## 🛠️ Tecnologias e conceitos utilizados

- Java
- Programação Orientada a Objetos (POO)
- Herança (`extends`)
- Encapsulamento
- Polimorfismo
- Sobrescrita de métodos (`@Override`)
- Construtores e `super()`
- Getters e Setters
- Scanner para entrada de dados
- Estruturas condicionais (`if`)
- Estruturas de repetição (`do-while`)
- Estrutura de decisão (`switch-case`)
- Tratamento de exceções (`try-catch`)

## 📂 Estrutura do projeto

```text
SistemaBancario/
│
├── Banco.java
├── Pagamento.java
├── ContaBancaria.java
└── ContaCorrente.java
```

## 🧩 Organização das classes

### Banco.java
Classe principal responsável pela execução do sistema, interação com o usuário e direcionamento das operações bancárias.

### Pagamento.java
Responsável pela leitura de valores informados pelo usuário, utilizando a classe Scanner.

### ContaBancaria.java
Responsável pelo gerenciamento dos dados da conta, incluindo titular, saldo, pagamentos, saques e depósitos.

### ContaCorrente.java
Herda características da classe ContaBancaria e implementa um limite adicional, sobrescrevendo o método de saque para permitir a utilização do limite disponível.

## ▶️ Como executar o projeto

1. Clone o repositório:

```bash
git clone URL_DO_REPOSITORIO
```

2. Abra o projeto em uma IDE, como VS Code ou IntelliJ IDEA.

3. Execute a classe `Banco.java`.

4. Informe o nome do titular e escolha uma operação no menu.

## 📚 Aprendizados

Durante o desenvolvimento, foram praticados:

- Organização e reutilização de código.
- Criação e relacionamento entre classes.
- Herança e sobrescrita de métodos.
- Encapsulamento de atributos.
- Implementação de regras de negócio.
- Manipulação de dados pelo terminal.

## 🎯 Objetivo

Consolidar conhecimentos em Java e Programação Orientada a Objetos por meio da construção de um sistema bancário, simulando situações práticas de gerenciamento de contas e operações financeiras.

---

**Projeto desenvolvido para fins de estudo e evolução na linguagem Java.**