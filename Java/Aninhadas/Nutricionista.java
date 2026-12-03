package Java.Aninhadas; // Declara que esta classe pertence ao pacote Java.Aninhadas

import java.util.ArrayList; // Importa ArrayList para armazenar a lista de pacientes

public class Nutricionista { // Classe que representa um nutricionista que gerencia pacientes
    private String name;                  // Atributo privado: nome do nutricionista
    private ArrayList<Paciente> pacientes; // Atributo privado: lista de pacientes do nutricionista

    // Construtor: inicializa o nome e a lista de pacientes
    public Nutricionista(String name) {
        this.name = name;                    // Atribui o valor recebido ao atributo name
        this.pacientes = new ArrayList<>();  // Inicializa a lista vazia de pacientes
    }

    // Método: cria um novo Paciente e adiciona à lista
    public void adicionarPaciente(String nome, int idade, double peso, double altura) {
        Paciente paciente = new Paciente(nome, idade, peso, altura); // Cria um novo objeto Paciente
        pacientes.add(paciente); // Adiciona o paciente à lista
    }

    // Método: remove o paciente da lista cujo nome seja igual ao informado
    public void removerPaciente(String nome) {
        pacientes.removeIf(paciente -> paciente.getNome().equals(nome)); // Lambda: remove se o nome bater
    }

    // Método: calcula o IMC e exibe o relatório do paciente
    public void gerarRelatorio(Paciente paciente) {
        double imc = paciente.getPeso() / (paciente.getAltura() * paciente.getAltura()); // Fórmula do IMC: peso / altura²
        String situacao;

        if (imc < 18.5) {          // IMC abaixo de 18.5: abaixo do peso
            situacao = "Abaixo do peso";
        } else if (imc < 25) {     // IMC entre 18.5 e 24.9: peso normal
            situacao = "Peso normal";
        } else if (imc < 30) {     // IMC entre 25 e 29.9: sobrepeso
            situacao = "Sobrepeso";
        } else {                   // IMC acima de 30: obesidade
            situacao = "Obesidade";
        }

        System.out.println("Relatório do Paciente:");          // Exibe o título do relatório
        System.out.println("Nome: " + paciente.getNome());     // Exibe o nome do paciente
        System.out.println("Idade: " + paciente.getIdade());   // Exibe a idade do paciente
        System.out.println("Peso: " + paciente.getPeso());     // Exibe o peso do paciente
        System.out.println("Altura: " + paciente.getAltura()); // Exibe a altura do paciente
        System.out.println("IMC: " + imc);                     // Exibe o IMC calculado
        System.out.println("Situação: " + situacao);           // Exibe a classificação do IMC
    }
}
