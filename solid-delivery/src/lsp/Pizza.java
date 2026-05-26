package lsp;

/** LSP: Pizza pode ser usada onde Produto é esperado sem causar problemas */
public class Pizza extends Produto {

    private String tamanho; // Pequena, Média, Grande

    public Pizza(String nome, double preco, String tamanho) {
        super(nome, preco);
        this.tamanho = tamanho;
    }

    @Override
    public String descricao() {
        return String.format("Pizza: %s (%s) | Preço: R$ %.2f", getNome(), tamanho, getPreco());
    }
}
