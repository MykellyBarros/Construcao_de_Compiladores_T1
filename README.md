# Trabalho 1 — Construção de Compiladores
## Alunas: Alice Cestari, Mykelly Barros e Samara Tavarez 
## 2024/2



Este repositório contém dois projetos independentes, cada um correspondente a uma atividade da disciplina Construção de Compiladores.

- **atividade1** — Analisador léxico e sintático para JSON simples
- **atividade2** — Analisador léxico e sintático para expressões de avaliação (calculadora simples)

## Pré-requisitos

- Java 17 ou superior (``javac`` e ``java`` no *PATH*)
- [JFlex](https://www.jflex.de/) instalado (versão 1.9+). O comando ``jflex`` deve estar disponível no *PATH*.

## Estrutura do projeto

```text
.
├── atividade1
│   ├── json_lex.flex          # Especificação léxica (JFlex)
│   ├── JsonSample.java        # Parser recursivo-descendente
│   ├── ParserVal.java         # Wrapper para valores semânticos
│   ├── Makefile               # Alvos de buildx
│   └── testes …
└── atividade2
    ├── avaliacao_lex.flex     # Especificação léxica (JFlex)
    ├── AvaliacaoSample.java   # Parser recursivo-descendente
    ├── ParserVal.java
    ├── Makefile
    └── testes …
```

## Como compilar

Cada pasta possui um ``Makefile`` simples. Entre na pasta desejada e execute:

```bash
make       # Gera Yylex.java (via JFlex) e compila as classes Java
```

Para limpar os artefatos gerados:

```bash
make clean
```

## Como executar

Após o *build*, execute o analisador passando um arquivo de entrada ou usando *stdin*.

### Atividade 1 — JSON

```bash
cd atividade1
make
java JsonSample teste_json_ok.txt      # valida um JSON
```

### Atividade 2 — Avaliação de expressões

```bash
cd atividade2
make
java AvaliacaoSample teste_ok1.txt      # avalia expressão
```

## Conjunto de testes

Cada atividade inclui arquivos ``teste_*`` com casos de sucesso (``ok``) e de erro (``erro``). Use-os para validar sua implementação.


