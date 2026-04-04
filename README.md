# 🏧 FIAP Bank ATM — Checkpoint 1

Simulador de terminal de autoatendimento (Caixa Eletrônico) desenvolvido em Java, como parte do Checkpoint 1 da disciplina **Domain Driven Design - Java** da FIAP.

---

## 📋 Sobre o Projeto

O **FIAP Bank ATM** é um protótipo de caixa eletrônico que roda via console, simulando o fluxo completo de autenticação e operações bancárias de um cliente. O sistema opera inteiramente em memória — sem banco de dados ou orientação a objetos avançada — utilizando as estruturas fundamentais da linguagem Java.

---

## ⚙️ Funcionalidades

### Fase A — Cadastro e Autenticação
- Coleta do nome completo do cliente com remoção de espaços acidentais (`.trim()`)
- Saudação personalizada com o primeiro nome extraído via `.split()`
- Cadastro de **senha forte**, validada por expressão regular com os critérios:
  - Mínimo de 8 caracteres
  - Ao menos uma letra maiúscula
  - Ao menos um número
  - Ao menos um caractere especial (`!@#$%^&*()-_+=?><`)
- Login com limite de **3 tentativas** — acesso bloqueado em caso de falha

### Fase B — Menu Principal
Menu exibido em loop com as seguintes opções:
- `[1]` Consultar Saldo
- `[2]` Fazer Depósito
- `[3]` Fazer Saque
- `[4]` Sair

### Fase C — Operações Bancárias
- **Saldo inicial:** R$ 0,00
- **Depósito:** valida que o valor seja maior que zero
- **Saque:** valida valor positivo e saldo suficiente
- **Saída:** exibe mensagem de agradecimento e encerra a sessão

---

## 🛡️ Robustez do Sistema

- Entradas inválidas (letras no lugar de números) são tratadas com `try/catch` e `NumberFormatException`
- Nenhuma operação encerra o programa de forma inesperada
- Strings comparadas com `.equals()` — nunca com `==`

---

## 🧰 Tecnologias e Conceitos Utilizados

- **Java** (versão 17+)
- Classe `Scanner` para entrada de dados via console
- Manipulação de `String` (`.trim()`, `.split()`, `.matches()`)
- Expressões Regulares (Regex)
- Estruturas de repetição (`while`, `for`)
- Condicionais (`if/else`)
- Tipos primitivos (`double`, `int`, `boolean`)
- Tratamento de exceções (`try/catch`)

---

## ▶️ Como Executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/seu-usuario/fiap-ddd-java-checkpoint1-atm.git
   ```

2. Navegue até a pasta do projeto:
   ```bash
   cd fiap-ddd-java-checkpoint1-atm
   ```

3. Compile o arquivo:
   ```bash
   javac src/FiapBankAtm.java -d out/
   ```

4. Execute a aplicação:
   ```bash
   java -cp out FiapBankAtm
   ```

---

## 📁 Estrutura do Projeto

```
fiap-ddd-java-checkpoint1-atm/
├── src/
│   └── FiapBankAtm.java   # Classe principal com toda a lógica do sistema
└── out/
    └── FiapBankAtm.class  # Bytecode gerado após compilação
```

---

## 👩‍💻 Autora

**Rayssa Aquino**  
RM: 562024  
Curso: Engenharia de Software — FIAP  
Turma: 2ESPG  
Disciplina: Domain Driven Design - Java  
Professor: Eduardo dos Santos Ramos
