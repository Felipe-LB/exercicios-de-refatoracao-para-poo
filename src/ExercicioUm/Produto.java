package ExercicioUm;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        setPreco(preco);
        setQuantidade(quantidade);
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        if (preco < 0) {
            System.out.println("Preço inválido!");
            this.preco = 0;
        } else {
            this.preco = preco;
        }
    }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0) {
            System.out.println("Valor inválido!");
            this.quantidade = 0;
        } else {
            this.quantidade = quantidade;
        }
    }

    public void exibirDetalhes() {
        System.out.println(
                "Produto: " + this.nome +
                        " | Preço: R$ " + this.preco +
                        " | Qtd: " + this.quantidade
        );
    }
}

