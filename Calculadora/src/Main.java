import java.util.Scanner;

public class Main {

    // Método para soma
    public static double somar(double a, double b) {
        return a + b;
    }

    // Método para subtração
    public static double subtrair(double a, double b) {
        return a - b;
    }

    // Método para multiplicação
    public static double multiplicar(double a, double b) {
        return a * b;
    }

    // Método para divisão com tratamento de erro
    public static double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Erro: divisão por zero não é permitida.");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        // Laço para permitir várias operações até o usuário sair
        do {
            // Exibição do menu
            System.out.println("\n===== MENU CALCULADORA =====");
            System.out.println("1 - Somar");
            System.out.println("2 - Subtrair");
            System.out.println("3 - Multiplicar");
            System.out.println("4 - Dividir");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            // Opção para sair do programa
            if (opcao == 0) {
                System.out.println("Programa encerrado. Até mais!");
                break;
            }

            // Validação da opção
            if (opcao < 0 || opcao > 4) {
                System.out.println("Opção inválida! Tente novamente.");
                continue;
            }

            // Solicita os números ao usuário
            System.out.print("Digite o primeiro número: ");
            double num1 = scanner.nextDouble();

            System.out.print("Digite o segundo número: ");
            double num2 = scanner.nextDouble();

            double resultado = 0;

            // Escolha da operação usando switch
            switch (opcao) {
                case 1:
                    resultado = somar(num1, num2);
                    break;
                case 2:
                    resultado = subtrair(num1, num2);
                    break;
                case 3:
                    resultado = multiplicar(num1, num2);
                    break;
                case 4:
                    resultado = dividir(num1, num2);
                    break;
            }

            // Exibe o resultado formatado
            System.out.printf("Resultado: %.2f%n", resultado);
            System.out.println("Operação realizada com sucesso!");

        } while (true);

        scanner.close();
    }
}
