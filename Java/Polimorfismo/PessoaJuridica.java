package Java.Polimorfismo; // Declara que esta classe pertence ao pacote Java.Polimorfismo

public class PessoaJuridica extends Pessoa { // PessoaJuridica herda de Pessoa, reaproveitando o atributo nome
    private String cnpj; // Atributo privado: CNPJ da pessoa jurídica

    // Construtor: repassa o nome para Pessoa e inicializa o cnpj
    public PessoaJuridica(String nome, String cnpj) {
        super(nome);      // Chama o construtor de Pessoa para inicializar o nome
        this.cnpj = cnpj; // Atribui o valor recebido ao atributo cnpj
    }

    // Getter: retorna o CNPJ da pessoa jurídica
    public String getCnpj() {
        return cnpj;
    }

    // Setter: define o CNPJ da pessoa jurídica
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj; // Atribui o novo valor ao atributo cnpj
    }
}
