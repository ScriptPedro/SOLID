package dip;

/** DIP: Implementação concreta — envio por Email */
public class NotificacaoEmail implements ServicoNotificacao {

    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[EMAIL → " + destinatario + "] " + mensagem);
    }
}
