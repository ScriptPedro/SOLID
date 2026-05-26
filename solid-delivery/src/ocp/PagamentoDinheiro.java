package ocp;

/** Pagamento em Dinheiro */
public class PagamentoDinheiro implements FormaPagamento {

    private double valorEntregue;

    public PagamentoDinheiro(double valorEntregue) {
        this.valorEntregue = valorEntregue;
    }

    @Override
    public void pagar(double valor) {
        double troco = valorEntregue - valor;
        System.out.printf("[Dinheiro] Recebido R$ %.2f | Troco: R$ %.2f%n", valorEntregue, troco);
    }
}
