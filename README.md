# 💰 Calculadora de Impostos sobre Ações

Este projeto foi desenvolvido como parte de um desafio técnico, com o objetivo de calcular o imposto sobre operações de compra e venda, obedecendo regras específicas de tributação.

A entrada e saída seguem o padrão via `stdin` e `stdout`, com dados em formato JSON.

---

## ✅ Decisões Técnicas e Arquiteturais

- **Programação Orientada a Objetos (POO)**: O projeto foi estruturado em classes que separam responsabilidades com clareza, visando legibilidade e manutenibilidade.
- **Responsabilidade Única**: Cada classe cumpre uma função específica (ex: cálculo, entrada, saída, parser, etc.), seguindo o princípio SRP (Single Responsibility Principle).
- **Separação por camadas**:
    - `service`: regras de negócio e cálculos
    - `util`: entrada/saída
    - `dto`: objetos de transporte de dados
- **Testes unitários** foram aplicados aos principais componentes para garantir a confiabilidade da lógica de cálculo.
- O código evita estado global entre múltiplas linhas de entrada, como especificado no enunciado.

---

## 📚 Justificativa do uso de bibliotecas

- **[Gson](https://github.com/google/gson)** (Google):
    - Biblioteca leve e robusta para parseamento e serialização de JSON.
    - Facilita a conversão entre objetos Java e estruturas JSON sem necessidade de escrever código manual de parsing.
    - Evita dependências pesadas (como Jackson) para um caso relativamente simples.

- **JUnit 5**:
    - Usado para garantir a correta execução das regras de imposto por meio de testes automatizados.
    - É o framework padrão da indústria para testes em Java, com suporte robusto no Maven e IDEs.

---

## ⚙️ Como compilar e executar o projeto

### Requisitos
- Java 21+
- Maven 3.8+

### Compilação

~~~~bash
mvn clean compile
~~~~

### Execução do projeto 
~~~~bash
mvn exec:java -q < arquivo.json
~~~~

### Execução dos testes
~~~~bash
mvn test
~~~~