package Java.Atributos; // Declara que esta classe pertence ao pacote Java.Atributos

public class Transacao { // Classe que representa uma transação financeira, demonstrando o uso de atributos final e static
    private final long idTransacao;              // Atributo final de instância: identificador único, não pode ser alterado após a inicialização
    private double valor;                        // Atributo de instância: valor da transação, pode ser alterado
    public static final double TAXA_TRANSACAO = 0.02; // Atributo estático e final: taxa fixa de 2%, compartilhada entre todos os objetos e imutável

    // Construtor: inicializa o identificador e o valor da transação
    public Transacao(long idTransacao, double valor) {
        this.idTransacao = idTransacao; // Atribui o identificador único — só pode ser atribuído aqui pois é final
        this.valor = valor;             // Atribui o valor da transação
    }

    // Método final: registra as informações da transação — não pode ser sobrescrito por subclasses
    public final void registrarLog() {
        System.out.println("Transação ID: " + idTransacao + ", Valor: " + valor); // Exibe o id e o valor da transação
    }

    // Método: altera o valor da transação
    public void alteraValor(double novoValor) {
        this.valor = novoValor; // Atualiza o valor da transação com o novo valor recebido
    }
}
