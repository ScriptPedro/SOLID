package dip;

/**
 * DIP: Abstração (interface) para notificações.
 * A classe de alto nível depende DESTA interface, nunca das implementações concretas.
 */
public interface ServicoNotificacao {
    void enviar(String destinatario, String mensagem);
}
