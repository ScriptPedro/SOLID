package ocp;

/** Pagamento via Cartão de Crédito/Débito */
public class PagamentoCartao implements FormaPagamento {

    private String numeroCartao;

    public PagamentoCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    @Override
    public void pagar(double valor) {
        System.out.printf("[Cartão] Cobrando R$ %.2f no cartão final %s%n",
                valor, numeroCartao.substring(numeroCartao.length() - 4));
    }
}
