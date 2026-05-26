package dip;

/** DIP: Implementação concreta — envio por SMS */
public class NotificacaoSMS implements ServicoNotificacao {

    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[SMS → " + destinatario + "] " + mensagem);
    }
}
