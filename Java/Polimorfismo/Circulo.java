package Java.Polimorfismo; // Declara que esta classe pertence ao pacote Java.Polimorfismo

public class Circulo implements FormaInterface { // Circulo implementa FormaInterface, obrigando a definir calculaArea() e calculaPerimetro()
    private double raio; // Atributo privado: raio do círculo

    // Construtor: inicializa o raio do círculo
    public Circulo(double raio) {
        this.raio = raio; // Atribui o valor recebido ao atributo raio
    }

    @Override // Implementa o método calculaArea() da interface FormaInterface
    public double calculaArea() {
        return Math.PI * raio * raio; // Calcula a área do círculo: π * r²
    }

    @Override // Implementa o método calculaPerimetro() da interface FormaInterface
    public double calculaPerimetro() {
        return 2 * Math.PI * raio; // Calcula o perímetro do círculo: 2 * π * r
    }
}
