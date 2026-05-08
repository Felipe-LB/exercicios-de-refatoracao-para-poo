package ExercicioQuatro;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class SistemaPedidosProcedural {
    private static List<String[]> produtosDisponiveis = new ArrayList<>();
    // [ID, Nome, Preco]
    private static List<String[]> itensPedido = new ArrayList<>();
    // [ID_Produto, Quantidade]
    public static void main(String[] args) {
// Inicializa alguns produtos
        produtosDisponiveis.add(new String[]{"1", "Laptop", "1500.00"});
        produtosDisponiveis.add(new String[]{"2", "Mouse", "25.00"});
        produtosDisponiveis.add(new String[]{"3", "Teclado", "75.00"});
        Scanner scanner = new Scanner(System.in);
        int opcao;
        do {
            System.out.println("\n--- Sistema de Pedidos ---");
            System.out.println("1. Adicionar Item ao Pedido");
            System.out.println("2. Ver Pedido Atual");
            System.out.println("3. Finalizar Pedido e Calcular Total");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {
                case 1:
                    System.out.print("ID do Produto: ");
                    String idProduto = scanner.nextLine();
                    System.out.print("Quantidade: ");
                    String quantidade = scanner.nextLine();
                    adicionarItemAoPedido(idProduto, quantidade);
                    break;
                case 2:
                    exibirPedidoAtual();
                    break;
                case 3:
                    finalizarPedido();
                    break;
            }
        } while (opcao != 0);
        scanner.close();
    }
    public static void adicionarItemAoPedido(String idProduto, String
            quantidade) {
        boolean produtoEncontrado = false;
        for (String[] produto : produtosDisponiveis) {
            if (produto[0].equals(idProduto)) {
                itensPedido.add(new String[]{idProduto, quantidade});
                System.out.println("Item adicionado ao pedido!");
                produtoEncontrado = true;
                break;
            }
        }
        if (!produtoEncontrado) {
            System.out.println("Produto com ID " + idProduto + " não encontrado.");
        }
    }
    public static void exibirPedidoAtual() {
        System.out.println("\n--- Itens no Pedido ---");
        if (itensPedido.isEmpty()) {
            System.out.println("Nenhum item no pedido.");
            return;
        }
        for (String[] item : itensPedido) {
            String idProduto = item[0];
            String quantidade = item[1];
            String nomeProduto = "Desconhecido";
            String precoProduto = "0.00";
            for (String[] produto : produtosDisponiveis) {
                if (produto[0].equals(idProduto)) {
                    nomeProduto = produto[1];
                    precoProduto = produto[2];
                    break;
                }
            }
            System.out.println("Produto: " + nomeProduto + " (ID: " +
                    idProduto + ") | Quantidade: " + quantidade + " | Preço Unitário: R$" +
                    precoProduto);
        }
    }
    public static void finalizarPedido() {
        System.out.println("\n--- Resumo do Pedido ---");
        double totalGeral = 0;
        if (itensPedido.isEmpty()) {
            System.out.println("Nenhum item no pedido para finalizar.");
            return;
        }
        for (String[] item : itensPedido) {
            String idProduto = item[0];
            int quantidade = Integer.parseInt(item[1]);
            double precoUnitario = 0;
            String nomeProduto = "Desconhecido";
            for (String[] produto : produtosDisponiveis) {
                if (produto[0].equals(idProduto)) {
                    precoUnitario = Double.parseDouble(produto[2]);
                    nomeProduto = produto[1];
                    break;
                }
            }
            double subtotal = precoUnitario * quantidade;
            System.out.println(" " + nomeProduto + " x " + quantidade + " =  R$" + String.format("%.2f", subtotal));
                    totalGeral += subtotal;
        }
        System.out.println("------------------------");
        System.out.println("Total do Pedido: R$" + String.format("%.2f",
                totalGeral));
        itensPedido.clear(); // Limpa o pedido após finalizar
        System.out.println("Pedido finalizado!");
    }
}
