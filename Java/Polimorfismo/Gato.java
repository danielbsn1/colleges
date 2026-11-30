package Java.Polimorfismo; // Declara que esta classe pertence ao pacote Java.Polimorfismo

public class Gato extends Animal { // Gato herda de Animal, reaproveitando o método makeSound()

    @Override // Indica que este método substitui o makeSound() da superclasse Animal
    public void makeSound() {
        System.out.println("O gato mia"); // Substitui o comportamento genérico pelo som específico do gato
    }
}
