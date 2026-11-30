package Java.Polimorfismo; // Declara que esta classe pertence ao pacote Java.Polimorfismo

public class Principal { // Classe principal que demonstra polimorfismo com figuras geométricas
    public static void main(String[] args) { // Método main: ponto de entrada do programa
        FormaInterface circulo = new Circulo(5.0);      // Cria um Circulo referenciado como FormaInterface (polimorfismo)
        FormaInterface retangulo = new Retangulo(4.0, 6.0); // Cria um Retangulo referenciado como FormaInterface (polimorfismo)

        System.out.println("Círculo:");
        System.out.println("Área do círculo: " + circulo.calculaArea());         // Chama calculaArea() implementado em Circulo
        System.out.println("Perímetro do círculo: " + circulo.calculaPerimetro()); // Chama calculaPerimetro() implementado em Circulo

        System.out.println("Retângulo:");
        System.out.println("Área do retângulo: " + retangulo.calculaArea());          // Chama calculaArea() implementado em Retangulo
        System.out.println("Perímetro do retângulo: " + retangulo.calculaPerimetro()); // Chama calculaPerimetro() implementado em Retangulo
    }
}
