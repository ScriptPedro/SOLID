package srp;

/**
 * Demonstração do SRP — Single Responsibility Principle.
 *
 * Cada classe tem uma única razão para mudar:
 *   Pedido          → muda se mudar os dados do pedido
 *   PedidoRepository → muda se mudar a forma de persistência
 *   PedidoPrinter   → muda se mudar o formato de exibição
 */
public class MainSRP {

    public static void main(String[] args) {
        // 1. Criar pedido
        Pedido pedido = new Pedido(1, "João Silva");
        pedido.adicionarItem("Pizza Margherita", 45.00);
        pedido.adicionarItem("Coca-Cola 2L", 12.00);

        // 2. Salvar pedido (responsabilidade do Repository)
        PedidoRepository repository = new PedidoRepository();
        repository.salvar(pedido);

        // 3. Exibir pedido (responsabilidade do Printer)
        PedidoPrinter printer = new PedidoPrinter();
        printer.exibir(pedido);
    }
}
