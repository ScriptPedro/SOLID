package isp;

/** ISP: Interface específica para gerenciamento de pedidos */
public interface GerenciadorPedidos {
    void criarPedido(String cliente);
    void cancelarPedido(int idPedido);
    void listarPedidos();
}
