package isp;

/** ISP: Interface específica para gerenciamento de entregas */
public interface GerenciadorEntregas {
    void atribuirEntregador(int idPedido, String entregador);
    void atualizarStatus(int idPedido, String status);
    void rastrearEntrega(int idPedido);
}
