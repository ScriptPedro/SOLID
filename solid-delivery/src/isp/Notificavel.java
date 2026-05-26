package isp;

/**
 * ISP: Interface específica para envio de notificações.
 * Implementada apenas por classes que realmente enviam notificações.
 */
public interface Notificavel {
    void enviarNotificacao(String destinatario, String mensagem);
}
