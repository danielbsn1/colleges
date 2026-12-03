# Classes Aninhadas

## O que é?

**Classes aninhadas** são classes declaradas dentro de outras classes ou interfaces. Elas são usadas para agrupar classes que só fazem sentido no contexto de outra classe, melhorando a organização e o encapsulamento do código.

Em Java existem 4 tipos de classes aninhadas:

---

## Tipos

### 1. Classe interna não-estática
Declarada dentro de uma classe sem o modificador `static`. Tem acesso direto a todos os atributos e métodos da classe externa, inclusive os `private`.

```java
public class ClasseExterna {
    private int x = 10;

    class ClasseAninhada {
        void mostrar() {
            System.out.println(x); // acessa x da classe externa diretamente
        }
    }
}
```
> Para instanciar: `ClasseExterna.ClasseAninhada obj = externa.new ClasseAninhada();`

---

### 2. Classe aninhada estática
Declarada com `static`. Não precisa de uma instância da classe externa para ser criada, mas só acessa os atributos **estáticos** da classe externa.

```java
public class Exe01 {
    static int CountStatic = 0;

    public static class Inner {
        void doInner() {
            System.out.println(CountStatic); // só acessa atributos estáticos
        }
    }
}
```
> Para instanciar: `Exe01.Inner i = new Exe01.Inner();`

---

### 3. Classe interna de método
Declarada dentro de um método. Existe apenas dentro do escopo daquele método e não é acessível fora dele.

```java
public void executar() {
    class ClasseInternaMetodo {
        void imprimir() {
            System.out.println("Classe Interna de Método");
        }
    }
    new ClasseInternaMetodo().imprimir();
}
```

---

### 4. Classe anônima
Criada e instanciada ao mesmo tempo, sem nome. Muito usada para implementar interfaces ou classes abstratas pontualmente.

```java
Runnable r = new Runnable() {
    public void run() {
        System.out.println("Executando");
    }
};
```

---

## Arquivos

| Arquivo | Tipo | Descrição |
|---------|------|-----------|
| `ClasseExterna.java` | Classe interna não-estática | Acessa atributo `private` da classe externa |
| `Outer.java` | Classe interna não-estática | Demonstra como instanciar uma classe interna |
| `Exe01.java` | Classe aninhada estática | Acessa apenas atributos estáticos da classe externa |
| `Conta.java` | Classe interna de método | Classe declarada e usada dentro de um método |
| `ExemploClasseInternaAnonima.java` | Classe anônima | Implementa `Runnable` anonimamente para criar uma thread |
| `InterfaceExterna.java` | Interface aninhada | Interface com outra interface declarada dentro dela |
| `Nutricionista.java` | Classe comum | Gerencia lista de pacientes com `ArrayList` |
| `Paciente.java` | Classe comum | Representa um paciente com peso e altura |
| `SistemaNutricionista.java` | Classe principal | Testa o sistema do nutricionista |

## Conceitos relacionados

- Classe interna não-estática acessa tudo da classe externa, inclusive `private`
- Classe aninhada estática só acessa membros `static` da classe externa
- Classe interna de método só existe dentro do escopo do método onde foi declarada
- Classe anônima é usada quando a implementação é simples e usada uma única vez
- `static` em classe aninhada não significa que a classe é estática, mas que não depende de instância da externa
