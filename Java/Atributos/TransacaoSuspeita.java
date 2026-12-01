package Java.Atributos; // Declara que esta classe pertence ao pacote Java.Atributos

public class TransacaoSuspeita extends Transacao { // TransacaoSuspeita herda de Transacao, reaproveitando id, valor e TAXA_TRANSACAO

    // Construtor: repassa idTransacao e valor para o construtor da superclasse Transacao
    public TransacaoSuspeita(long idTransacao, double valor) {
        super(idTransacao, valor); // Chama o construtor de Transacao para inicializar os atributos herdados
    }
}
