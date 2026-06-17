import java.util.List;
import java.util.Scanner;

public class CadastroProdutos {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        GerenciadorArquivos arquivos = new GerenciadorArquivos("planilha_produtos.csv");
        CadastroManager sistema = new CadastroManager(arquivos);

        int opcao;
        do {
            System.out.println("\n========================================================");
            System.out.println("                   CADASTRO DE PRODUTOS                 ");
            System.out.println("========================================================");
            System.out.println("   1 - Adicionar produto");
            System.out.println("   2 - Listar produtos ");
            System.out.println("   3 - Atualizar produto");
            System.out.println("   4 - Remover produto");
            System.out.println("   0 - Sair do sistema");
            System.out.println("========================================================");
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    System.out.println("\n--- CADASTRO DE PRODUTO ---");
                    System.out.print("Nome do produto: ");
                    String nome = scanner.nextLine();
                    int qtd = lerInteiro("Quantidade: ");
                    // CORRIGIDO: Removido o número "1" que estava sobrando no texto
                    double preco = lerDouble("Preço unitário: ");
                    sistema.adicionarProduto(nome, qtd, preco);
                    System.out.println("\nProduto salvo na lista e enviado à Planilha!");
                    break;

                case 2:
                    List<Produto> lista = sistema.obterTodos();
                    if (lista.isEmpty()) {
                        System.out.println("\nNenhum produto cadastrado até o momento.");
                    } else {
                        System.out.println("\n====================================================================");
                        System.out.println("                   LISTA DE PRODUTOS CADASTRADOS                    ");
                        System.out.println("====================================================================");
                        // Cabeçalho da tabela com espaçamento fixo
                        System.out.printf("| %-4s | %-25s | %-10s | %-12s |\n", "ID", "NOME DO PRODUTO", "ESTOQUE", "PREÇO");
                        System.out.println("--------------------------------------------------------------------");
                        
                        for (Produto p : lista) {
                            String qtdComUnidade = p.getQuantidade() + " un";
                            
                            // Garante que se o nome for gigante, ele não quebre o alinhamento da tabela
                            String nomeCortado = p.getNome();
                            if (nomeCortado.length() > 25) {
                                nomeCortado = nomeCortado.substring(0, 22) + "...";
                            }

                            // Formatação das colunas alinhadas
                            System.out.printf("| %-4d | %-25s | %-10s | R$ %9.2f |\n", 
                                    p.getId(), 
                                    nomeCortado, 
                                    qtdComUnidade, 
                                    p.getPreco());
                        }
                    
                        System.out.println("====================================================================");
                        System.out.printf("   Total de itens distintos no estoque: %d\n", lista.size());
                        System.out.println("====================================================================");
                    }
                    break;

                case 3:
                    System.out.println("\n--- ALTERAR PRODUTO ---");
                    int idAtu = lerInteiro("Digite o ID do produto: ");
                    if (sistema.buscarPorId(idAtu) == null) {
                        System.out.println("\nID não encontrado.");
                    } else {
                        System.out.print("Novo nome: ");
                        String novoNome = scanner.nextLine();
                        int novaQtd = lerInteiro("Nova quantidade: ");
                        double novoPreco = lerDouble("Novo preco: ");
                        sistema.atualizarProduto(idAtu, novoNome, novaQtd, novoPreco);
                        System.out.println("\nAlterações salvas com sucesso!");
                    }
                    break;

                case 4:
                    System.out.println("\n--- EXCLUIR PRODUTO ---");
                    int idRem = lerInteiro("Digite o ID para remover: ");
                    if (sistema.removerProduto(idRem)) {
                        System.out.println("\nO produto foi excluído da planilha.");
                    } else {
                        System.out.println("\nID não encontrado.");
                    }
                    break;

                case 0:
                    System.out.println("\nSaindo...");
                    break;

                default:
                    System.out.println("\nOpção incorreta.");
            }
        } while (opcao != 0);
    }

    private static int lerInteiro(String mensagem) { 
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Double.parseDouble(scanner.nextLine().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um preço válido.");
            }
        }
    }
}