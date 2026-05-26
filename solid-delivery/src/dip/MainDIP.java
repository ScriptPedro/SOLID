package dip;

/**
 * Demonstração do DIP — Dependency Inversion Principle.
 *
 * GerenciadorPedidos nunca instancia Email, SMS ou WhatsApp diretamente.
 * Depende apenas de ServicoNotificacao (abstração).
 * A implementação concreta é decidida aqui, na camada de composição (main).
 */
public class MainDIP {

    public static void main(String[] args) {

        System.out.println("=== Notificação via Email ===");
        GerenciadorPedidos gerenciadorEmail =
                new GerenciadorPedidos(new NotificacaoEmail());
        gerenciadorEmail.confirmarPedido("ana@email.com", 101);
        gerenciadorEmail.pedidoSaindoParaEntrega("ana@email.com", 101);

        System.out.println("\n=== Notificação via SMS ===");
        GerenciadorPedidos gerenciadorSMS =
                new GerenciadorPedidos(new NotificacaoSMS());
        gerenciadorSMS.confirmarPedido("+5543999990000", 102);

        System.out.println("\n=== Notificação via WhatsApp ===");
        GerenciadorPedidos gerenciadorWpp =
                new GerenciadorPedidos(new NotificacaoWhatsApp());
        gerenciadorWpp.confirmarPedido("+5543988880000", 103);
        gerenciadorWpp.pedidoSaindoParaEntrega("+5543988880000", 103);
    }
}
