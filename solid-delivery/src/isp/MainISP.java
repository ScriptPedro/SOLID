package isp;

/**
 * Demonstração do ISP — Interface Segregation Principle.
 *
 * Cada classe implementa apenas as interfaces que realmente usa.
 * Nenhuma classe é forçada a implementar métodos desnecessários.
 */
public class MainISP {

    public static void main(String[] args) {
        System.out.println("=== Serviço de Pedidos ===");
        ServicoPedidos pedidos = new ServicoPedidos();
        pedidos.criarPedido("Maria Oliveira");
        pedidos.criarPedido("Carlos Souza");
        pedidos.listarPedidos();

        System.out.println("\n=== Serviço de Entregas ===");
        ServicoEntregas entregas = new ServicoEntregas();
        entregas.atribuirEntregador(1, "Rodrigo");
        entregas.atualizarStatus(1, "A caminho");
        entregas.rastrearEntrega(1);
        entregas.gerarRelatorio();
    }
}
