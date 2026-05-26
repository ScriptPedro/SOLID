package ocp;

/**
 * OCP: ProcessadorPagamento depende da ABSTRAÇÃO (FormaPagamento),
 * não de implementações concretas.
 * Nunca precisará ser modificado quando novos meios de pagamento forem criados.
 */
public class ProcessadorPagamento {

    public void processar(FormaPagamento forma, double valor) {
        System.out.println("Iniciando processamento de pagamento...");
        forma.pagar(valor);
        System.out.println("Pagamento concluído!\n");
    }
}
