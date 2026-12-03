package Java.Aninhadas; // Declara que esta classe pertence ao pacote Java.Aninhadas

public class Paciente { // Classe que representa um paciente do nutricionista com dados físicos
    private String nome;   // Atributo privado: nome do paciente
    private int idade;     // Atributo privado: idade do paciente
    private double peso;   // Atributo privado: peso do paciente em kg
    private double altura; // Atributo privado: altura do paciente em metros

    // Construtor: inicializa todos os atributos do paciente
    public Paciente(String nome, int idade, double peso, double altura) {
        this.nome = nome;     // Atribui o valor recebido ao atributo nome
        this.idade = idade;   // Atribui o valor recebido ao atributo idade
        this.peso = peso;     // Atribui o valor recebido ao atributo peso
        this.altura = altura; // Atribui o valor recebido ao atributo altura
    }

    // Getter: retorna o nome do paciente
    public String getNome() { return nome; }

    // Getter: retorna a idade do paciente
    public int getIdade() { return idade; }

    // Getter: retorna o peso do paciente
    public double getPeso() { return peso; }

    // Getter: retorna a altura do paciente
    public double getAltura() { return altura; }
}
