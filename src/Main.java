import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos produtos deseja cadastras? ");
        int qtd = sc.nextInt();
        sc.nextLine();

        Produto[] produtos = new Produto[qtd];

        for (int i = 0; i < qtd; i++) {
            System.out.println("\nProduto " + (i + 1) + ":");
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Preço: ");
            double preco = sc.nextDouble();
            sc.nextLine();

            produtos[i] = new Produto(nome, preco);
        }

        System.out.println("\nProdutos Cadastrados:");
        for (Produto p : produtos) {
            p.imprimirInformacoes();
        }

        Produto maisCaro = produtos[0];
        for (int i = 1; i < produtos.length; i++) {
            if (produtos[i].getPreco() > maisCaro.getPreco()) {
                maisCaro = produtos[i];
            }
        }

        System.out.println("\nProduto mais caro: " + maisCaro.getNome() + " | Preço: " + maisCaro.getPreco());

        sc.close();
    }
}