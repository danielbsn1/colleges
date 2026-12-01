# Atributos

## O que é?

**Atributos** são as variáveis que pertencem a uma classe e representam o estado de um objeto. Em Java existem dois tipos principais:

- **Atributo de instância**: cada objeto tem o seu próprio valor
- **Atributo estático** (`static`): compartilhado entre todos os objetos da classe, existe independente de instâncias

Além disso, atributos podem ser marcados com `final`, o que impede que seu valor seja alterado após a inicialização.

## Tipos de atributos

```
static final → constante de classe, compartilhada e imutável (ex: TAXA_TRANSACAO)
static       → compartilhada entre todos os objetos
final        → imutável após inicialização, mas cada objeto tem a sua (ex: idTransacao)
(nenhum)     → atributo de instância comum, pode ser alterado (ex: valor)
```

## Métodos final

Um método marcado com `final` **não pode ser sobrescrito** por subclasses:

```java
public final void registrarLog() { ... } // TransacaoSuspeita não pode sobrescrever este método
```

## Arquivos

| Arquivo | Descrição |
|---------|-----------|
| `Transacao.java` | Demonstra `final`, `static final` e método `final` em uma transação financeira |
| `TransacaoSuspeita.java` | Herda de `Transacao`, demonstrando que atributos e métodos `final` são herdados mas não sobrescritos |
| `MainActivity.java` | Demonstra atributos estáticos com `NumberFormat` em uma calculadora de gorjeta |

## Exemplo

```java
public class Transacao {
    private final long idTransacao;              // final: não muda após criação
    public static final double TAXA = 0.02;      // static final: constante da classe

    public final void registrarLog() { ... }     // final: subclasses não podem sobrescrever
}
```

## Conceitos relacionados

- `static` — atributo pertence à classe, não ao objeto
- `final` em atributo — valor não pode ser alterado após a inicialização
- `final` em método — método não pode ser sobrescrito por subclasses
- `static final` — constante de classe (convenção: nome em MAIÚSCULAS)
- `private` — atributo acessível apenas dentro da própria classe
