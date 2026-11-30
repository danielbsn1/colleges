# Interfaces

## O que é?

Uma **interface** é um contrato que define quais métodos uma classe deve implementar, sem definir como. Diferente de classes abstratas, interfaces não têm atributos de instância nem construtores. Uma classe pode implementar várias interfaces ao mesmo tempo.

Em Java, usa-se `interface` para declarar e `implements` para usar.

## Como funciona?

```
FormaGeometrica (interface)        AnimalInterface (interface)
└── calculaArea()                  └── emitirSom()

Animal.Alimentacao (interface)
└── alimentar()
    └── Tigre implements Animal.Alimentacao
```

## Arquivos

| Arquivo | Descrição |
|---------|-----------|
| `AnimalInterface.java` | Interface com o método `emitirSom()` |
| `Ave.java` | Interface com o método `voar()` |
| `Mamifero.java` | Interface com o método `amamentar()` |
| `FiguraGeometrica.java` | Interface com o método `calcularArea()` |
| `FiguraColorida.java` | Interface com o método `getColor()` |
| `Animal.java` | Classe com interface interna `Alimentacao` |
| `Tigre.java` | Herda de `Animal` e implementa `Animal.Alimentacao` |
| `Funcionario.java` | Classe com interface interna `IReajuste` e implementação `ReajusteFuncionario` |
| `OperaçaoMatematica.java` | Interface `IOperacao` com implementações: Soma, Subtracao, Multiplicacao, Divisao |
| `Programa.java` | Classe principal que testa o reajuste salarial |

## Exemplo

```java
public interface FormaGeometrica {
    double calcularArea(); // contrato: quem implementar deve calcular a área
}

public class Circulo implements FormaGeometrica {
    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}
```

## Conceitos relacionados

- `interface` — define um contrato sem implementação
- `implements` — declara que uma classe cumpre o contrato de uma interface
- Uma classe pode implementar várias interfaces: `class A implements B, C`
- `@Override` — confirma que o método implementa o contrato da interface
- Diferença para classe abstrata: interface não tem atributos nem construtores
