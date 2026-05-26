package lsp;

/**
 * LSP: Classe base Produto.
 * Todas as subclasses devem poder substituí-la sem quebrar o comportamento esperado.
 */
public class Produto {

    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome()    { return nome; }
    public double getPreco()   { return preco; }

    public String descricao() {
        return String.format("Produto: %s | Preço: R$ %.2f", nome, preco);
    }

    /** Todos os produtos são elegíveis para pedido por padrão */
    public boolean disponivelParaPedido() {
        return true;
    }
}
