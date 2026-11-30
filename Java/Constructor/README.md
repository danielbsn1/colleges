# Construtores

## O que é?

Um **construtor** é um método especial chamado automaticamente quando um objeto é criado com `new`. Ele serve para inicializar os atributos do objeto. Em Java, o construtor tem o mesmo nome da classe e não tem tipo de retorno.

## Tipos de construtores

- **Construtor padrão** (sem parâmetros): inicializa com valores fixos
- **Construtor parametrizado**: recebe valores externos para inicializar os atributos
- **Construtor com `super()`**: chama o construtor da superclasse (usado em herança)

## Como funciona?

```java
public class Retangulo {
    public Retangulo() {           // construtor padrão
        altura = 10;
        largura = 5;
    }

    public Retangulo(double a, double l) { // construtor parametrizado
        this.altura = a;
        this.largura = l;
    }
}
```

## Arquivos

| Arquivo | Descrição |
|---------|-----------|
| `Retangulo.java` | Exemplo com construtor padrão e parametrizado |
| `Carro.java` | Exemplo com construtor padrão e parametrizado |
| `Produto.java` | Superclasse com construtor parametrizado |
| `Livro.java` | Herda de Produto, usa `super()` no construtor |
| `Eletronico.java` | Herda de Produto, usa `super()` no construtor |
| `Animal.java` | Superclasse com construtor e método `emitirSom()` |
| `Cachorro.java` | Herda de Animal, sobrescreve `emitirSom()` |
| `Gato.java` | Herda de Animal, sobrescreve `emitirSom()` |
| `Principal.java` | Demonstra polimorfismo com Animal, Cachorro e Gato |
| `Main.java` | Cria objetos Livro e Eletronico e exibe suas informações |

## Exemplo com herança

```java
public class Livro extends Produto {
    public Livro(String nome, double preco, String descricao, String autor) {
        super(nome, preco, descricao); // inicializa os atributos de Produto
        this.autor = autor;
    }
}
```

## Conceitos relacionados

- `new` — cria uma instância e chama o construtor
- `this` — referencia o próprio objeto dentro da classe
- `super()` — chama o construtor da superclasse
- Sobrecarga de construtores: mesma classe com construtores de parâmetros diferentes
