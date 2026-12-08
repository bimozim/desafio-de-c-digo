# Desafios de Lógica em Java ☕

Repositório de estudos com **três exercícios de lógica de programação em Java 21**. Cada desafio é independente, executável pelo terminal e contém comentários curtos para facilitar a revisão.

> **Nota:** soluções criadas com auxílio de IA para fins de estudo. O objetivo é compreender, testar e adaptar cada algoritmo.

## Desafios

| Arquivo | Tema | O que praticar |
| --- | --- | --- |
| [SistemaDeNotas.java](src/SistemaDeNotas.java) | Notas e aprovação | Arrays, laços, média e validação |
| [CaixaEletronico.java](src/CaixaEletronico.java) | Conta simulada | Menu, métodos, `switch` e saldo |
| [AnalisadorDePalavras.java](src/AnalisadorDePalavras.java) | Frequência de palavras | `String`, `Map`, contagem e ordenação |

## Pré-requisito

Instale o **JDK 21** (ou uma versão posterior compatível). Não são necessárias bibliotecas externas, Maven nem banco de dados.

## Como executar

Clone o repositório:

```bash
git clone https://github.com/bimozim/desafio-de-c-digo.git
cd desafio-de-c-digo
```

Compile e execute um desafio por vez:

```bash
javac src/SistemaDeNotas.java
java -cp src SistemaDeNotas
```

Troque `SistemaDeNotas` por `CaixaEletronico` ou `AnalisadorDePalavras` para testar os outros programas.

> O comando `javac` cria arquivos `.class` em `src/`. Eles não precisam ser enviados ao GitHub e são ignorados pelo `.gitignore`.

## Exemplos para testar

### 1. Sistema de notas

Entrada: notas `8`, `7`, `9` e `6`.

Resultado esperado: média **7,50** e situação **APROVADO** (critério fictício do exercício: média maior ou igual a 7).

Experimente também uma nota inválida, por exemplo `12`, para exercitar a validação.

### 2. Caixa eletrônico

Saldo inicial fictício: **R$ 500,00**.

Sequência de ações: consultar saldo, depositar `150`, sacar `200` e consultar novamente.

Saldo final esperado: **R$ 450,00**. Um saque maior que o saldo deve ser rejeitado.

**Atenção:** é apenas uma simulação didática, sem contas bancárias ou dinheiro real.

### 3. Analisador de palavras

Texto: `Java é legal, Java é útil!`

Saída esperada, sem diferenciar maiúsculas e minúsculas:

```text
java: 2
é: 2
legal: 1
útil: 1
```

As palavras são exibidas pela maior frequência; empates seguem ordem alfabética.

## Próximas práticas sugeridas

- Criar testes unitários para a lógica, separando entrada/saída de console.
- Acrescentar opções de repetição e novos critérios de validação.
- Explicar a complexidade dos algoritmos e comparar alternativas de implementação.

**Uso:** material educacional e de portfólio, não um sistema comercial.
