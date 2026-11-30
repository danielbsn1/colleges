# Coesão

## O que é?

**Coesão** mede o quanto os métodos e atributos de uma classe estão relacionados entre si. Uma classe coesa tem **uma única responsabilidade** — faz bem uma coisa só.

- **Alta coesão**: cada classe tem um propósito claro e bem definido — bom
- **Baixa coesão**: uma classe faz coisas demais, misturando responsabilidades — ruim

## Como funciona?

Uma `Calculadora` coesa só faz operações matemáticas. Ela não salva arquivos, não exibe telas, não acessa banco de dados — só calcula.

```java
public class Calculadora {
    public int somar(int a, int b)      { return a + b; }
    public int subtrair(int a, int b)   { return a - b; }
    public int multiplicar(int a, int b){ return a * b; }
    public double dividir(int a, int b) { return (double) a / b; }
}
```

Cada método tem **uma única responsabilidade** dentro do contexto da classe.

## Arquivos

| Arquivo | Descrição |
|---------|-----------|
| `Calculadora.java` | Exemplo de alta coesão: cada método realiza uma única operação matemática |

## Conceitos relacionados

- **Princípio da Responsabilidade Única (SRP)**: uma classe deve ter apenas um motivo para mudar
- Alta coesão leva a classes menores, mais fáceis de entender e testar
- Coesão e acoplamento são complementares: alta coesão tende a reduzir o acoplamento
