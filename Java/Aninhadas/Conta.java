package Java.Aninhadas; // Declara que esta classe pertence ao pacote Java.Aninhadas

public class Conta { // Classe que demonstra o uso de classe interna de método
    // Método: define e usa uma classe interna localmente dentro do método
    public void executar() {
        // Classe interna de método: existe apenas dentro deste método, não é acessível fora dele
        class ClasseInternaMetodo {
            // Método: exibe uma mensagem identificando a classe interna de método
            public void imprimir() {
                System.out.println("Classe Interna de Método"); // Imprime a mensagem no console
            }
        }

        ClasseInternaMetodo obj = new ClasseInternaMetodo(); // Cria uma instância da classe interna
        obj.imprimir(); // Chama o método da classe interna
    }
}
