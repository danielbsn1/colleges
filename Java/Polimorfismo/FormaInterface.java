package Java.Polimorfismo; // Declara que esta interface pertence ao pacote Java.Polimorfismo

public interface FormaInterface { // Interface que define o contrato para figuras geométricas
    double calculaArea();       // Método abstrato: toda classe que implementar esta interface deve calcular a área
    double calculaPerimetro();  // Método abstrato: toda classe que implementar esta interface deve calcular o perímetro
}
