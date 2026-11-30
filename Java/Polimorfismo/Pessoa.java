package Java.Polimorfismo; // Declara que esta classe pertence ao pacote Java.Polimorfismo

public class Pessoa { // Classe base (superclasse) que representa uma pessoa genérica
    private String nome; // Atributo privado: nome da pessoa

    // Construtor: inicializa o nome da pessoa
    public Pessoa(String nome) {
        this.nome = nome; // Atribui o valor recebido ao atributo nome
    }

    // Getter: retorna o nome da pessoa
    public String getNome() {
        return nome;
    }

    // Setter: define o nome da pessoa
    public void setNome(String nome) {
        this.nome = nome; // Atribui o novo valor ao atributo nome
    }
}
