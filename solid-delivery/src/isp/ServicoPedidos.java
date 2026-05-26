package isp;

import java.util.ArrayList;
import java.util.List;

/**
 * ISP: Implementa apenas GerenciadorPedidos e Notificavel.
 * NÃO implementa GerenciadorEntregas nem Relatorivel,
 * pois essas não são responsabilidades desta classe.
 */
public class ServicoPedidos implements GerenciadorPedidos, Notificavel {

    private List<String> pedidos = new ArrayList<>();

    @Override
    public void criarPedido(String cliente) {
        int id = pedidos.size() + 1;
        pedidos.add(cliente);
        System.out.println("[Pedidos] Pedido #" + id + " criado para: " + cliente);
        enviarNotificacao(cliente, "Seu pedido #" + id + " foi recebido!");
    }

    @Override
    public void cancelarPedido(int idPedido) {
        System.out.println("[Pedidos] Pedido #" + idPedido + " cancelado.");
    }

    @Override
    public void listarPedidos() {
        System.out.println("[Pedidos] Total de pedidos: " + pedidos.size());
        pedidos.forEach(p -> System.out.println("  - " + p));
    }

    @Override
    public void enviarNotificacao(String destinatario, String mensagem) {
        System.out.println("[Notificação → " + destinatario + "] " + mensagem);
    }
}
