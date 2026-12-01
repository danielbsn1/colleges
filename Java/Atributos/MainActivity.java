package Java.Atributos; // Declara que esta classe pertence ao pacote Java.Atributos

import java.text.NumberFormat; // Importa NumberFormat para formatar valores monetários e percentuais

public class MainActivity { // Classe que representa uma calculadora de gorjeta (tip calculator)

    // Atributo estático privado: formata valores como moeda (ex: R$ 10,00) — compartilhado entre todas as instâncias
    private static final NumberFormat currencyFormat = NumberFormat.getCurrencyInstance();

    // Atributo estático privado: formata valores como percentual (ex: 18%) — compartilhado entre todas as instâncias
    private static final NumberFormat percentFormat = NumberFormat.getPercentInstance();

    private double billAmount = 0.0;       // Atributo de instância: valor da conta inserido pelo usuário
    private double customPorcentage = 0.18; // Atributo de instância: percentual de gorjeta padrão (18%)

    // Método: calcula e exibe o valor da gorjeta e o total da conta
    public void calcularGorjeta() {
        double tip = billAmount * customPorcentage;   // Calcula a gorjeta: valor da conta * percentual
        double total = billAmount + tip;              // Calcula o total: valor da conta + gorjeta

        System.out.println("Valor da conta: " + currencyFormat.format(billAmount)); // Exibe o valor da conta formatado
        System.out.println("Gorjeta (" + percentFormat.format(customPorcentage) + "): " + currencyFormat.format(tip)); // Exibe a gorjeta formatada
        System.out.println("Total: " + currencyFormat.format(total)); // Exibe o total formatado
    }

    public static void main(String[] args) { // Método main: ponto de entrada do programa
        MainActivity calc = new MainActivity(); // Cria uma instância da calculadora
        calc.billAmount = 150.0;               // Define o valor da conta
        calc.customPorcentage = 0.20;          // Define o percentual de gorjeta para 20%
        calc.calcularGorjeta();                // Calcula e exibe os resultados
    }
}
