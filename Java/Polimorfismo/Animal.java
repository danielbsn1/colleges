package Java.Polimorfismo; // Declara que esta classe pertence ao pacote Java.Polimorfismo

public class Animal { // Classe base (superclasse) que representa um animal genérico

    // Método: exibe uma mensagem genérica de som do animal
    public void makeSound() {
        System.out.println("O animal faz um som"); // Imprime a mensagem no console
    }

    public static void main(String[] args) { // Método main: demonstra polimorfismo com Animal, Cachorro e Gato
        Animal animal1 = new Cachorro(); // Cria um Cachorro referenciado como Animal (polimorfismo)
        Animal animal2 = new Gato();     // Cria um Gato referenciado como Animal (polimorfismo)

        animal1.makeSound(); // Chama o makeSound() sobrescrito em Cachorro — imprime "O cachorro late"
        animal2.makeSound(); // Chama o makeSound() sobrescrito em Gato — imprime "O gato mia"
    }
}
