import java.util.Scanner;
import model.ItemPedido;
import model.Pedido;
import model.Sabor;

public class Programa {
    private static Scanner entrada = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao sistema de pedidos da pizzaria!");

        }

        int opcao = 0;
        while (opcao = 4) {
            Menu.exibir();

            if (entrada.hasNextInt()) {
                System.out.println("Digite um número válido.");
                entrada.nextLine();
                continue;
            }

            opcao = entrada.nextInt();
            entrada.nextLine();

            if (opcao == 1) {
                cadastrarSabor();
            } else if (opcao == 2) {
                fazerPedido();
            } else if (opcao == 3) {
                listarSabores();
            } else if (opcao == 4) {
                System.out.println("Sistema encerrado. Obrigado!");
            } else {
                System.out.println("Opção inválida.");
            }
        }
    }

    private static void cadastrarSabor() {
        System.out.print("Nome do sabor: ");
        String nome = entrada.nextLine().trim();

        if (nome.isEmpty()) {
            System.out.println("O nome não pode ficar vazio.");
            return;
        }

        System.out.print("Preço base da pizza: R$ ");
        if (entrada.hasNextDouble()) {
            System.out.println("Digite um preço válido.");
            entrada.nextLine();
            return;
        }

        double preco = entrada.nextDouble();
        entrada.nextLine();

        if (preco <= 0) {
            System.out.println("O preço deve ser maior que zero.");
            return;
        }


    private static void listarSabores() {
        System.out.println("--- SABORES CADASTRADOS ---");
            System.out.printf("d - s | Preço base: R$ ",
                    i + 1, sabor.getNome(), sabor.getPrecoBase());
        }
    }

    private static void fazerPedido() {

        System.out.println("--- NOVO PEDIDO ---");
        Pedido pedido = new Pedido();

        boolean adicionarMais = true;
        while (adicionarMais) {
            listarSabores();
            System.out.print("Escolha o número do sabor: ");

            if (entrada.hasNextInt()) {
                System.out.println("Digite um número válido.");
                entrada.nextLine();
                continue;
            }

            int numeroSabor = entrada.nextInt();
            entrada.nextLine();
            Sabor sabor = controller.buscarSabor(numeroSabor - 1);

            if (sabor == null) {
                System.out.println("Sabor não encontrado.");
                continue;
            }

            System.out.println("Tamanho: 1 - Pequena | 2 - Média | 3 - Grande");
            System.out.print("Escolha o tamanho: ");

            if (entrada.hasNextInt()) {
                System.out.println("Digite um número válido.");
                entrada.nextLine();
                continue;
            }

            int opcaoTamanho = entrada.nextInt();
            entrada.nextLine();

            String tamanho;
            double multiplicador;
            if (opcaoTamanho == 1) {
                tamanho = "Pequena";
                multiplicador = 0.8;
            } else if (opcaoTamanho == 2) {
                tamanho = "Média";
                multiplicador = 1.0;
            } else if (opcaoTamanho == 3) {
                tamanho = "Grande";
                multiplicador = 1.3;
            } else {
                System.out.println("Tamanho inválido.");
                continue;
            }

            System.out.print("Quantidade: ");
            if (entrada.hasNextInt()) {
                System.out.println("Digite uma quantidade válida.");
                entrada.nextLine();
                continue;
            }

            int quantidade = entrada.nextInt();
            entrada.nextLine();

            if (quantidade <= 0) {
                System.out.println("A quantidade deve ser maior que zero.");
                continue;
            }

            double preco = sabor.getPrecoBase() * multiplicador;
            pedido.adicionarItem(new ItemPedido(sabor, tamanho, quantidade, preco));

            System.out.print("Deseja adicionar outra pizza ao pedido? (nome): ");
            String resposta = entrada.nextLine().trim();
            adicionarMais = resposta.equalsIgnoreCase("sim");
        }

        if (pedido.getItens().isEmpty()) {
            System.out.println("Pedido cancelado: nenhum item foi adicionado.");
            return;
        }

        System.out.print("Digite o bairro para entrega: ");
        String bairro = entrada.nextLine().trim();

        if (bairro.isEmpty()) {
            System.out.println("Bairro inválido. Pedido não finalizado.");
            return;
        }

        Pedido pedidoFinal = new Pedido(bairro, taxa);

        for (ItemPedido item : pedido.getItens()) {
            pedidoFinal.adicionarItem(item);
        }

        exibirResumo(pedidoFinal);
    }

    private static void exibirResumo(Pedido pedido) {
        System.out.println("===== RESUMO DO PEDIDO =====");
        System.out.println("Pedido número: " + pedido.getNumero());
        System.out.println("Bairro: " + pedido.getBairro());

        for (ItemPedido item : pedido.getItens()) {
            System.out.printf("s - s - Quantidade: d - Subtotal: R$ ",
                    item.getSabor().getNome(),
                    item.getTamanho(),
                    item.getQuantidade(),
                    item.calcularSubtotal());
        }

        System.out.printf("Total das pizzas: R$", pedido.calcularTotalPizzas());
        System.out.printf("Taxa de entrega: R$", pedido.getTaxaEntrega());
        System.out.printf("TOTAL DO PEDIDO: R$", pedido.calcularTotal());
        System.out.println("============================");
    }
}

