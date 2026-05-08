package ExercicioUm;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaInventario {
    // "Banco de dados" em memória: [Nome, Preco, Quantidade]
    private static List<Produto> produtos = new ArrayList<>();
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;
        do {
            System.out.println("\n--- Inventário ---");
            System.out.println("1. Adicionar Produto");
            System.out.println("2. Listar Produtos");
            System.out.println("3. Calcular Valor Total do Estoque");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Preço: ");
                    double preco = scanner.nextDouble();
                    System.out.print("Quantidade: ");
                    int qtd = scanner.nextInt();
                    adicionarProduto(nome, preco, qtd);
                    break;
                case 2:
                    listarProdutos();
                    break;
                case 3:
                    calcularTotal();
                    break;
            }
        } while (opcao != 0);
    }
    public static void adicionarProduto(String nome, Double preco, int
            qtd) {
        Produto produto = new Produto(nome, preco, qtd);
        produtos.add(produto);
        System.out.println("Produto adicionado!");
    }
    public static void listarProdutos() {
        System.out.println("\n--- Lista de Produtos ---");
        for (Produto p : produtos) {
            p.exibirDetalhes();
        }
    }
    public static void calcularTotal() {
        double total = 0;
        for (Produto p : produtos) {
// Perigo: conversão direta de strings soltas
            total += p.getPreco() * p.getQuantidade();
        }
        System.out.println("Valor total do estoque: R$ " + total);
    }
}
