package Java.Polimorfismo; // Declara que esta classe pertence ao pacote Java.Polimorfismo

public class Calculadora { // Classe que demonstra polimorfismo por sobrecarga de métodos

    // Método add para inteiros: retorna a soma de dois valores inteiros
    public int add(int a, int b) {
        return a + b;
    }

    // Método add para doubles: mesmo nome, parâmetros diferentes (sobrecarga)
    public double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) { // Método main: ponto de entrada do programa
        Calculadora calc = new Calculadora(); // Cria uma instância de Calculadora

        int resultado1 = calc.add(5, 3);       // Chama o método add(int, int) — retorna 8
        double resultado2 = calc.add(5.5, 3.2); // Chama o método add(double, double) — retorna 8.7

        System.out.println("Resultado inteiro: " + resultado1);  // Exibe o resultado da soma de inteiros
        System.out.println("Resultado double: " + resultado2);   // Exibe o resultado da soma de doubles
    }
}
