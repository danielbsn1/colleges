package Java.Polimorfismo; // Declara que esta classe pertence ao pacote Java.Polimorfismo

public class Cachorro extends Animal { // Cachorro herda de Animal, reaproveitando o método makeSound()

    @Override // Indica que este método substitui o makeSound() da superclasse Animal
    public void makeSound() {
        System.out.println("O cachorro late"); // Substitui o comportamento genérico pelo som específico do cachorro
    }
}
