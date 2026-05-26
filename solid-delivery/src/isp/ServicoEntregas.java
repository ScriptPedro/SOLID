package isp;

/**
 * ISP: Implementa apenas GerenciadorEntregas e Relatorivel.
 * NÃO precisa implementar GerenciadorPedidos nem Notificavel.
 */
public class ServicoEntregas implements GerenciadorEntregas, Relatorivel {

    @Override
    public void atribuirEntregador(int idPedido, String entregador) {
        System.out.println("[Entregas] Entregador '" + entregador
                + "' atribuído ao pedido #" + idPedido);
    }

    @Override
    public void atualizarStatus(int idPedido, String status) {
        System.out.println("[Entregas] Pedido #" + idPedido + " → Status: " + status);
    }

    @Override
    public void rastrearEntrega(int idPedido) {
        System.out.println("[Entregas] Rastreando pedido #" + idPedido + " em tempo real...");
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("[Relatório] Relatório de entregas gerado com sucesso.");
    }
}
