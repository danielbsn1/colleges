package Java.Polimorfismo; // Declara que esta classe pertence ao pacote Java.Polimorfismo

public class Retangulo implements FormaInterface { // Retangulo implementa FormaInterface, obrigando a definir calculaArea() e calculaPerimetro()
    private double largura; // Atributo privado: largura do retângulo
    private double altura;  // Atributo privado: altura do retângulo

    // Construtor: inicializa largura e altura do retângulo
    public Retangulo(double largura, double altura) {
        this.largura = largura; // Atribui o valor recebido ao atributo largura
        this.altura = altura;   // Atribui o valor recebido ao atributo altura
    }

    @Override // Implementa o método calculaArea() da interface FormaInterface
    public double calculaArea() {
        return largura * altura; // Calcula a área do retângulo: largura * altura
    }

    @Override // Implementa o método calculaPerimetro() da interface FormaInterface
    public double calculaPerimetro() {
        return 2 * (largura + altura); // Calcula o perímetro do retângulo: 2 * (largura + altura)
    }
}
