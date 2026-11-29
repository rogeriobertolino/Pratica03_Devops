# Prática 03 - Cadastro de Produto

[![Cadastro de Produto](https://github.com/rogeriobertolino/Pratica03_Devops/actions/workflows/java.yml/badge.svg)](https://github.com/rogeriobertolino/Pratica03_Devops/actions/workflows/java.yml)

Programa em Java que cadastra produtos e mostra seus detalhes no terminal, com uma pipeline de integração contínua (CI) no GitHub Actions.

## Arquivos

- `Produto.java`: classe com nome, preço, quantidade e o método `mostrarDetalhes()`.
- `Main.java`: cria e exibe dois produtos. O segundo é o desafio adicional.
- `.github/workflows/java.yml`: pipeline de CI.

## Como executar

Requer o JDK instalado (a pipeline usa o Java 21).

```bash
javac Main.java Produto.java
java Main
```

Saída esperada:

```text
Produto: Mouse
Preço: R$ 89.90
Quantidade: 10

Produto: Teclado
Preço: R$ 149.90
Quantidade: 5
```

## Pipeline

A cada push na branch `master`, o GitHub Actions:

1. baixa o código;
2. configura o Java 21 (Temurin);
3. compila o programa;
4. executa o programa.
