package ocp;

/**
 * Demonstração do OCP — Open/Closed Principle.
 *
 * ProcessadorPagamento está FECHADO para modificação,
 * mas ABERTO para extensão via novos tipos de FormaPagamento.
 */
public class MainOCP {

    public static void main(String[] args) {
        ProcessadorPagamento processador = new ProcessadorPagamento();

        processador.processar(new PagamentoCartao("1234567890123456"), 57.00);
        processador.processar(new PagamentoPix("joao@email.com"), 57.00);
        processador.processar(new PagamentoDinheiro(60.00), 57.00);

        // Para adicionar "Pagamento via Voucher", basta criar PagamentoVoucher
        // implementando FormaPagamento — zero alterações no código acima!
    }
}
