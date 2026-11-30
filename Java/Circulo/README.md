# Círculo

## O que é?

Esta pasta contém um exemplo prático de **classe com atributos e métodos**, aplicando conceitos de encapsulamento e atributos estáticos com o cálculo da área de um círculo.

## Como funciona?

A classe `AreaCirculo` encapsula o valor de `pi` como atributo estático (compartilhado entre todos os objetos) e calcula a área automaticamente quando o raio é definido via setter.

```
raio → setRaio() → calcula área = π * r² → getArea()
```

## Arquivos

| Arquivo | Descrição |
|---------|-----------|
| `AreaCirculo.java` | Classe com atributo estático `pi`, setter que calcula a área e getters |
| `Principal.java` | Cria um objeto `AreaCirculo`, define o raio e exibe a área calculada |

## Exemplo

```java
AreaCirculo c = new AreaCirculo();
c.setRaio(5.0);
System.out.println(c.getArea()); // 78.53975
```

## Conceitos relacionados

- `static` — atributo compartilhado entre todas as instâncias da classe
- Setter com lógica: além de atribuir, já calcula o valor derivado
- Encapsulamento: `pi`, `raio` e `area` são `private`, acessados por getters
