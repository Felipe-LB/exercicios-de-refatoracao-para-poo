package ExercicioQuatro;

public class ItemPedido {
    private Produto produto;
    private int quantidade;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double calcularSubtotal(){
        return produto.getPreco() * this.quantidade;
    }
    public void exibirItem() {
        System.out.println(
                produto.getNome() +
                        " | Quantidade: " + quantidade +
                        " | Subtotal: R$ " +
                        calcularSubtotal()
        );
    }
}
