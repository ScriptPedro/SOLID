package lsp;

/** LSP: Hamburguer pode ser usado onde Produto é esperado sem causar problemas */
public class Hamburguer extends Produto {

    private boolean temBacon;

    public Hamburguer(String nome, double preco, boolean temBacon) {
        super(nome, preco);
        this.temBacon = temBacon;
    }

    @Override
    public String descricao() {
        String bacon = temBacon ? " + Bacon" : "";
        return String.format("Hamburguer: %s%s | Preço: R$ %.2f", getNome(), bacon, getPreco());
    }
}
