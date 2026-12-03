package Java.Aninhadas; // Declara que esta classe pertence ao pacote Java.Aninhadas

public class Outer { // Classe externa que contém uma classe interna não-estática
    public static void main(String[] args) { // Método main: ponto de entrada do programa
        Outer o = new Outer();   // Cria uma instância da classe externa
        Inner i = o.new Inner(); // Cria uma instância da classe interna — exige uma instância da classe externa
        i.doInnner();            // Chama o método da classe interna
    }

    // Classe interna não-estática: só pode ser instanciada a partir de um objeto da classe externa
    class Inner {
        // Método: exibe uma mensagem identificando a classe interna
        public void doInnner() {
            System.out.println("Inner class"); // Imprime a mensagem no console
        }
    }
}
