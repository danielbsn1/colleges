package Java.Aninhadas; // Declara que esta classe pertence ao pacote Java.Aninhadas

public class ExemploClasseInternaAnonima { // Classe que demonstra o uso de classe interna anônima
    public static void main(String[] args) { // Método main: ponto de entrada do programa
        // Classe anônima: implementa a interface Runnable sem criar um arquivo ou classe nomeada
        Runnable runnable = new Runnable() {
            public void run() { // Implementa o método run() da interface Runnable
                System.out.println("Executando um Runnable"); // Exibe a mensagem quando a thread for executada
            }
        };

        Thread thread = new Thread(runnable); // Cria uma nova thread passando o Runnable anônimo
        thread.start(); // Inicia a execução da thread, que chamará o método run()
    }
}
