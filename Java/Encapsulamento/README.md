# Encapsulamento

## O que é?

**Encapsulamento** é o princípio de esconder os detalhes internos de uma classe, expondo apenas o necessário. Os atributos ficam `private` e o acesso é feito por métodos públicos chamados **getters** e **setters**.

Isso protege os dados de modificações indevidas e facilita a manutenção do código.

## Como funciona?

```
private String nome;   ← atributo escondido

public String getNome() { return nome; }   ← getter: lê o valor
public void setNome(String nome) { ... }   ← setter: altera o valor
```

## Arquivos

| Arquivo | Descrição |
|---------|-----------|
| `Aluno.java` | Atributos privados com getters para matrícula, nome e CPF |
| `Conta.java` | Conta bancária com saldo encapsulado e métodos `debito()` e `credito()` |
| `Controle.java` | Classe que acessa os dados encapsulados de Aluno e Conta |
| `Imprimir.java` | Exibe os dados usando os getters |

## Exemplo

```java
public class Conta {
    private double saldo; // ninguém acessa diretamente

    public double getSaldo() { return saldo; }

    public void credito(double valor) { saldo += valor; } // controla como o saldo muda
    public void debito(double valor)  { saldo -= valor; }
}
```

## Conceitos relacionados

- `private` — atributo acessível apenas dentro da própria classe
- `public` — acessível de qualquer lugar
- `protected` — acessível dentro do pacote e pelas subclasses
- Getter: método que retorna o valor de um atributo privado
- Setter: método que define o valor de um atributo privado
