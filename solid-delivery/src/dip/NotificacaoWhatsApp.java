package dip;

/** DIP: Implementação concreta — envio por WhatsApp */
public class NotificacaoWhatsApp implements ServicoNotificacao {

    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[WHATSAPP → " + destinatario + "] " + mensagem);
    }
}
