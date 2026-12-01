import java.util.Scanner;
import java.util.ArrayList;

public class Lista {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> Lista = new ArrayList<>();
        
        int opcao;

        do {
            System.out.println("Escolha uma opção:");
            System.out.println("1. Adicionar item à lista");
            System.out.println("2. Remover item da lista");
            System.out.println("3. Exibir itens da lista");
            System.out.println("4. Sair");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer do scanner

            switch (opcao) {
                case 1:
                    System.out.print("Digite o item a ser adicionado: ");
                    String itemAdicionar = scanner.nextLine();
                    Lista.add(itemAdicionar);
                    System.out.println("Item adicionado à lista.");
                    break;
                case 2:
                    System.out.print("Digite o item a ser removido: ");
                    String itemRemover = scanner.nextLine();
                    if (Lista.remove(itemRemover)) {
                        System.out.println("Item removido da lista.");
                    } else {
                        System.out.println("Item não encontrado na lista.");
                    }
                    break;
                case 3:
                    System.out.println("Itens na lista:");
                    for (String item : Lista) {
                        System.out.println("- " + item);
                    }
                    break;
                case 4:
                    System.out.println("Saindo do programa.");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 4);
        
        scanner.close();
    }
}