package Java.Aninhadas; // Declara que esta classe pertence ao pacote Java.Aninhadas

public class ClasseExterna { // Classe externa que contém uma classe aninhada não-estática
    private int x = 10; // Atributo privado da classe externa: acessível pela classe aninhada

    // Método: cria uma instância da classe aninhada e chama seu método
    public void fazerAlgo() {
        ClasseAninhada teste = new ClasseAninhada(); // Cria uma instância da classe aninhada
        teste.mostrarValorX();                       // Chama o método da classe aninhada
    }

    // Classe aninhada não-estática: tem acesso direto aos atributos privados da classe externa
    private class ClasseAninhada {
        // Método: acessa e exibe o atributo x da classe externa diretamente
        public void mostrarValorX() {
            System.out.println(x); // Acessa x da ClasseExterna sem precisar de referência explícita
        }
    }
}
