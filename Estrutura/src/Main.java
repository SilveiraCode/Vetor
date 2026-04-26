import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Defina o tamanho inicial do vetor: ");
        int tamInicial = scanner.nextInt();
        Vetor meuVetor = new Vetor(tamInicial);

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- MENU INTERATIVO ---");
            System.out.println("1. Inserir (no final)");
            System.out.println("2. Inserir em posição específica");
            System.out.println("3. Remover elemento");
            System.out.println("4. Buscar elemento");
            System.out.println("5. Exibir vetor");
            System.out.println("6. Ver status (Tamanho vs Elementos)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor para inserir: ");
                    int val = scanner.nextInt();
                    meuVetor.inserir(val);
                    System.out.println("Inserido com sucesso!");
                    break;

                case 2:
                    System.out.print("Digite a posição: ");
                    int pos = scanner.nextInt();
                    System.out.print("Digite o valor: ");
                    int valPos = scanner.nextInt();
                    meuVetor.inserirNaPosicao(pos, valPos);
                    break;

                case 3:
                    System.out.print("Digite o valor que deseja remover: ");
                    int valRem = scanner.nextInt();
                    boolean removido = meuVetor.remover(valRem);
                    if (removido) {
                        System.out.println("Elemento removido.");
                    } else {
                        System.out.println("Elemento não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Digite o valor para buscar: ");
                    int valBusca = scanner.nextInt();
                    int posicao = meuVetor.buscar(valBusca);
                    if (posicao != -1) {
                        System.out.println("Valor encontrado na posição: " + posicao);
                    } else {
                        System.out.println("Valor não encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Conteúdo do vetor: ");
                    meuVetor.exibir();
                    System.out.println();
                    break;

                case 6:
                    System.out.println("Capacidade atual (tamanho): " + meuVetor.getTamanho());
                    System.out.println("Quantidade de elementos: " + meuVetor.getNumElementos());
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
        scanner.close();
    }
}