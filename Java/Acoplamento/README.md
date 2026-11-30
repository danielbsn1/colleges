# Acoplamento

## O que é?

**Acoplamento** mede o grau de dependência entre classes. Quanto mais uma classe depende de outra diretamente, maior o acoplamento — e mais difícil fica manter e testar o código.

- **Alto acoplamento**: uma classe cria suas dependências internamente com `new` — ruim
- **Baixo acoplamento**: as dependências são recebidas de fora (injeção de dependência) — bom

## Como funciona?

**Alto acoplamento (ruim):**
```java
public Pedido(Cliente cliente) {
    this.estoque = new Estoque();           // cria a dependência aqui dentro
    this.notificacao = new NotificacaoService(); // difícil de testar e trocar
}
```

**Baixo acoplamento (bom):**
```java
public Pedido(Cliente cliente, ServicoEstoque estoque, ServicoNotificacao notificacao) {
    this.estoque = estoque;         // recebe a dependência de fora
    this.notificacao = notificacao; // fácil de trocar por outra implementação
}
```

## Arquivos

| Arquivo | Descrição |
|---------|-----------|
| `Pedido.java` | Exemplo de **alto acoplamento**: cria `Estoque` e `NotificacaoService` internamente |
| `Cliente.java` | Representa um cliente com nome e email |
| `Estoque.java` | Gerencia a disponibilidade e atualização de produtos |
| `ItemPedido.java` | Representa um item dentro de um pedido |
| `NotificacaoService.java` | Envia notificações por email |
| `ServicoEstoque.java` | Versão desacoplada do serviço de estoque |
| `ServicoNotificacao.java` | Versão desacoplada do serviço de notificação |
| `CarrinhosCompra.java` | Exemplo de **baixo acoplamento**: recebe as dependências pelo construtor |

## Conceitos relacionados

- Alto acoplamento: uso de `new` dentro da classe para criar dependências
- Baixo acoplamento: dependências recebidas pelo construtor (injeção de dependência)
- Coesão e acoplamento andam juntos: classes coesas tendem a ter menor acoplamento
