package srp;

import java.util.ArrayList;
import java.util.List;

/**
 * SRP: Responsabilidade única — SALVAR pedidos.
 * Simula um repositório em memória (poderia ser um banco de dados).
 */
public class PedidoRepository {

    private List<Pedido> banco = new ArrayList<>();

    public void salvar(Pedido pedido) {
        banco.add(pedido);
        System.out.println("[Repository] Pedido #" + pedido.getId() + " salvo com sucesso.");
    }

    public Pedido buscarPorId(int id) {
        return banco.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Pedido> listarTodos() {
        return banco;
    }
}
