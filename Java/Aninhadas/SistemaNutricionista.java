package Java.Aninhadas; // Declara que esta classe pertence ao pacote Java.Aninhadas

public class SistemaNutricionista { // Classe principal que testa o sistema do nutricionista
    public static void main(String[] args) { // Método main: ponto de entrada do programa
        Nutricionista nutricionista = new Nutricionista("Dra. Ana"); // Cria um nutricionista com nome

        nutricionista.adicionarPaciente("João", 25, 70.5, 1.75);  // Adiciona paciente com nome, idade, peso e altura
        nutricionista.adicionarPaciente("Maria", 30, 60.0, 1.65); // Adiciona paciente com nome, idade, peso e altura

        Paciente joao = new Paciente("João", 25, 70.5, 1.75);   // Cria objeto Paciente para gerar o relatório
        Paciente maria = new Paciente("Maria", 30, 60.0, 1.65); // Cria objeto Paciente para gerar o relatório

        nutricionista.gerarRelatorio(joao);  // Gera e exibe o relatório com IMC do João
        System.out.println();
        nutricionista.gerarRelatorio(maria); // Gera e exibe o relatório com IMC da Maria

        nutricionista.removerPaciente("João"); // Remove o paciente João da lista
    }
}
