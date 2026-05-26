package srp;

/**
 * SRP: Responsabilidade única — EXIBIR informações do pedido.
 * Não conhece regras de negócio nem persistência.
 */
public class PedidoPrinter {

    public void exibir(Pedido pedido) {
        System.out.println("=============================");
        System.out.println("Pedido #" + pedido.getId());
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Itens:");
        pedido.getItens().forEach(item -> System.out.println("  - " + item));
        System.out.printf("Total: R$ %.2f%n", pedido.getTotal());
        System.out.println("=============================");
    }
}
