package dip;

/**
 * DIP: Classe de alto nível que depende da ABSTRAÇÃO ServicoNotificacao,
 * nunca das implementações concretas (Email, SMS, WhatsApp).
 *
 * O serviço de notificação é injetado via construtor (Injeção de Dependência),
 * permitindo trocar ou combinar meios de notificação sem alterar esta classe.
 */
public class GerenciadorPedidos {

    private final ServicoNotificacao notificacao;

    // Injeção de Dependência via construtor
    public GerenciadorPedidos(ServicoNotificacao notificacao) {
        this.notificacao = notificacao;
    }

    public void confirmarPedido(String cliente, int idPedido) {
        System.out.println("[Sistema] Pedido #" + idPedido + " confirmado para " + cliente);
        notificacao.enviar(cliente, "Pedido #" + idPedido + " confirmado! Em breve sairá para entrega.");
    }

    public void pedidoSaindoParaEntrega(String cliente, int idPedido) {
        System.out.println("[Sistema] Pedido #" + idPedido + " saiu para entrega.");
        notificacao.enviar(cliente, "Seu pedido #" + idPedido + " está a caminho!");
    }
}
