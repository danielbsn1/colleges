# Polimorfismo

## O que é?

**Polimorfismo** significa "muitas formas". Em Java, é a capacidade de um objeto se comportar de formas diferentes dependendo do seu tipo real. Existem dois tipos principais:

- **Polimorfismo por sobrescrita** (`@Override`): a subclasse redefine um método da superclasse
- **Polimorfismo por sobrecarga**: o mesmo método existe com parâmetros diferentes na mesma classe

## Como funciona?

```
Animal (superclasse)
├── Cachorro → makeSound() imprime "O cachorro late"
└── Gato    → makeSound() imprime "O gato mia"

Animal a = new Cachorro(); // referência Animal, objeto Cachorro
a.makeSound();             // chama o makeSound() do Cachorro
```

O Java decide em tempo de execução qual método chamar com base no tipo real do objeto.

## Arquivos

| Arquivo | Descrição |
|---------|-----------|
| `Animal.java` | Superclasse com `makeSound()` genérico e `main()` de demonstração |
| `Cachorro.java` | Sobrescreve `makeSound()` com o som do cachorro |
| `Gato.java` | Sobrescreve `makeSound()` com o som do gato |
| `FormaInterface.java` | Interface com `calculaArea()` e `calculaPerimetro()` |
| `Circulo.java` | Implementa `FormaInterface` com as fórmulas do círculo |
| `Retangulo.java` | Implementa `FormaInterface` com as fórmulas do retângulo |
| `Principal.java` | Demonstra polimorfismo com `FormaInterface` referenciando `Circulo` e `Retangulo` |
| `Calculadora.java` | Demonstra sobrecarga: dois métodos `add()` com parâmetros diferentes |
| `Pessoa.java` | Superclasse com nome |
| `PessoaFisica.java` | Herda de Pessoa e adiciona CPF |
| `PessoaJuridica.java` | Herda de Pessoa e adiciona CNPJ |

## Exemplos

**Sobrescrita:**
```java
Animal a = new Cachorro();
a.makeSound(); // imprime "O cachorro late"
```

**Sobrecarga:**
```java
calc.add(5, 3);       // chama add(int, int)
calc.add(5.5, 3.2);   // chama add(double, double)
```

## Conceitos relacionados

- `@Override` — indica que o método sobrescreve o da superclasse
- Referência do tipo pai pode apontar para objeto filho: `Animal a = new Cachorro()`
- O método chamado é decidido em **tempo de execução** (dynamic dispatch)
- Sobrecarga é decidida em **tempo de compilação**
