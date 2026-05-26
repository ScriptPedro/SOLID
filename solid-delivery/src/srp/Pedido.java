package srp;

import java.util.ArrayList;
import java.util.List;

/**
 * SRP: Pedido representa apenas os DADOS do pedido.
 * Não sabe salvar nem exibir — essas responsabilidades ficam em outras classes.
 */
public class Pedido {

    private int id;
    private String cliente;
    private List<String> itens;
    private double total;

    public Pedido(int id, String cliente) {
        this.id = id;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.total = 0.0;
    }

    public void adicionarItem(String item, double preco) {
        itens.add(item);
        total += preco;
    }

    public int getId()           { return id; }
    public String getCliente()   { return cliente; }
    public List<String> getItens() { return itens; }
    public double getTotal()     { return total; }
}
