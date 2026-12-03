package Java.Aninhadas; // Declara que esta classe pertence ao pacote Java.Aninhadas

public class Exe01 { // Classe que demonstra o uso de classe estática aninhada
    static int CountStatic = 0;    // Atributo estático da classe externa: compartilhado entre todos os objetos, acessível pela classe aninhada estática
    int CountNonStatic = 0;        // Atributo de instância da classe externa: não acessível pela classe aninhada estática

    // Classe aninhada estática: não precisa de uma instância da classe externa para ser criada
    public static class Inner {
        // Método: acessa o atributo estático da classe externa diretamente
        public void doInnner() {
            System.out.println(CountStatic); // Acessa CountStatic da Exe01 — permitido pois é estático
        }
    }
}
