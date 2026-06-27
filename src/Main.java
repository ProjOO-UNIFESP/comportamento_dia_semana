import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ContextoDiaSemana contexto = new ContextoDiaSemana();

        boolean rodando = true;
        while (rodando) {
            exibirMenu();
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> {
                    System.out.print("Informe seu nome: ");
                    String usuario = scanner.nextLine().trim();
                    System.out.print("Informe uma tarefa, meta ou informação adicional: ");
                    String informacao = scanner.nextLine().trim();

                    // Define a estratégia pelo dia atual e executa
                    contexto.definirEstrategiaPorDiaAtual();
                    System.out.println("\n" + "-".repeat(50));
                    contexto.executar(usuario, informacao);
                    System.out.println("-".repeat(50) + "\n");
                }
                case "2" -> {
                    System.out.print("Informe seu nome: ");
                    String usuario = scanner.nextLine().trim();
                    System.out.print("Informe o dia da semana (ex: quarta-feira): ");
                    String dia = scanner.nextLine().trim();
                    System.out.print("Informe uma tarefa, meta ou informação adicional: ");
                    String informacao = scanner.nextLine().trim();

                    // Define a estratégia manualmente e executa
                    contexto.definirEstrategiaPorNome(dia);
                    System.out.println("\n" + "-".repeat(50));
                    contexto.executar(usuario, informacao);
                    System.out.println("-".repeat(50) + "\n");
                }
                case "0" -> {
                    System.out.println("Encerrando... Até mais!");
                    rodando = false;
                }
                default -> System.out.println("Opção inválida. Tente novamente.\n");
            }
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("=".repeat(50));
        System.out.println("  Comportamento por Dia da Semana");
        System.out.println("=".repeat(50));
        System.out.println("1. Usar o dia de hoje automaticamente");
        System.out.println("2. Informar um dia manualmente");
        System.out.println("0. Sair");
        System.out.println("=".repeat(50));
        System.out.print("Escolha uma opção: ");
    }
}
