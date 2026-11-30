# Herança

## O que é?

Herança é um dos pilares da Programação Orientada a Objetos. Ela permite que uma classe **filha** (subclasse) herde atributos e métodos de uma classe **pai** (superclasse), evitando repetição de código e criando uma relação do tipo "é um".

Em Java, herança é declarada com a palavra-chave `extends`.

## Como funciona?

```
Pessoa (superclasse)
├── Aluno      → herda nome, cpf, data
├── Professor  → herda nome, cpf, data + salario, disciplina
└── Funcionario → herda nome, cpf, data + salario, cargo, dataAdmissao
```

A subclasse usa `super(...)` no construtor para chamar o construtor da superclasse e inicializar os atributos herdados.

## Arquivos

| Arquivo | Descrição |
|---------|-----------|
| `Pessoa.java` | Superclasse com os atributos comuns: nome, cpf e data |
| `Aluno.java` | Herda de Pessoa e adiciona o atributo matrícula |
| `Professor.java` | Herda de Pessoa e adiciona salário e disciplina |
| `Funcionario.java` | Herda de Pessoa e adiciona salário, cargo e data de admissão |

## Exemplo

```java
public class Aluno extends Pessoa {
    public Aluno(String nome, String cpf, Date data) {
        super(nome, cpf, data); // chama o construtor de Pessoa
    }
}
```

## Conceitos relacionados

- `extends` — declara que uma classe herda de outra
- `super()` — chama o construtor da superclasse
- `protected` — modificador que permite acesso pelos filhos mas não por classes externas
