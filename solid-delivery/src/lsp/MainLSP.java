package lsp;

import java.util.Arrays;
import java.util.List;

/**
 * Demonstração do LSP — Liskov Substitution Principle.
 *
 * O método exibirCardapio() recebe List<Produto> e funciona
 * corretamente com Pizza, Hamburguer e Bebida sem nenhuma verificação
 * de tipo (instanceof) — qualquer subclasse pode substituir Produto.
 */
public class MainLSP {

    public static void exibirCardapio(List<Produto> cardapio) {
        System.out.println("===== CARDÁPIO =====");
        for (Produto p : cardapio) {
            // LSP: chamamos p.descricao() sem saber o tipo concreto — funciona para todos
            System.out.println(p.descricao());
            System.out.println("Disponível: " + (p.disponivelParaPedido() ? "Sim" : "Não"));
        }
        System.out.println("====================");
    }

    public static void main(String[] args) {
        List<Produto> cardapio = Arrays.asList(
            new Pizza("Calabresa", 49.90, "Grande"),
            new Hamburguer("Smash Burguer", 32.00, true),
            new Bebida("Coca-Cola", 8.00, "350ml", true)
        );

        exibirCardapio(cardapio);
    }
}
