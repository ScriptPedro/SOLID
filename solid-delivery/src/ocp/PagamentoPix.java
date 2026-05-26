package ocp;

/** Pagamento via PIX */
public class PagamentoPix implements FormaPagamento {

    private String chavePix;

    public PagamentoPix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void pagar(double valor) {
        System.out.printf("[PIX] Transferindo R$ %.2f para a chave: %s%n", valor, chavePix);
    }
}
