package lsp;

/** LSP: Bebida pode ser usada onde Produto é esperado sem causar problemas */
public class Bebida extends Produto {

    private String volume; // ex: "350ml", "2L"
    private boolean gelada;

    public Bebida(String nome, double preco, String volume, boolean gelada) {
        super(nome, preco);
        this.volume = volume;
        this.gelada = gelada;
    }

    @Override
    public String descricao() {
        String temp = gelada ? "Gelada" : "Natural";
        return String.format("Bebida: %s %s (%s) | Preço: R$ %.2f", getNome(), volume, temp, getPreco());
    }
}
