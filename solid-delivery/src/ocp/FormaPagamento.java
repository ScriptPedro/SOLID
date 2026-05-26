package ocp;

/**
 * OCP: Abstração base para formas de pagamento.
 *
 * Para adicionar um novo meio de pagamento, basta criar uma nova classe
 * que implemente esta interface — sem modificar nenhum código existente.
 */
public interface FormaPagamento {
    void pagar(double valor);
}
