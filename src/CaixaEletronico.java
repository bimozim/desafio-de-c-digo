import java.util.Scanner;

/**
 * Desafio 2: simulação de operações bancárias no console.
 * Valores são inteiros em centavos para evitar erros com ponto flutuante.
 */
public class CaixaEletronico {
    private static long saldoCentavos = 50_000; // R$ 500,00

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int opcao;
            do {
                System.out.println("\n=== Caixa Eletrônico (simulação) ===");
                System.out.println("1 - Consultar saldo");
                System.out.println("2 - Depositar");
                System.out.println("3 - Sacar");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");
                String entrada = scanner.nextLine().trim();
                try {
                    opcao = Integer.parseInt(entrada);
                } catch (NumberFormatException ex) {
                    opcao = -1;
                }

                switch (opcao) {
                    case 1 -> mostrarSaldo();
                    case 2 -> movimentar(scanner, true);
                    case 3 -> movimentar(scanner, false);
                    case 0 -> System.out.println("Operação encerrada.");
                    default -> System.out.println("Opção inválida.");
                }
            } while (opcao != 0);
        }
    }

    private static void mostrarSaldo() {
        System.out.printf("Saldo: R$ %d,%02d%n",
                saldoCentavos / 100, saldoCentavos % 100);
    }

    private static void movimentar(Scanner scanner, boolean deposito) {
        System.out.print("Valor em reais (ex.: 25,50): ");
        String texto = scanner.nextLine().trim().replace(',', '.');

        try {
            // BigDecimal faz a conversão exata de reais para centavos.
            java.math.BigDecimal valor = new java.math.BigDecimal(texto);
            long centavos = valor.movePointRight(2).longValueExact();

            if (centavos <= 0) {
                System.out.println("Informe um valor positivo.");
            } else if (!deposito && centavos > saldoCentavos) {
                System.out.println("Saldo insuficiente.");
            } else if (deposito && centavos > Long.MAX_VALUE - saldoCentavos) {
                System.out.println("Valor acima do limite da simulação.");
            } else {
                saldoCentavos += deposito ? centavos : -centavos;
                System.out.println("Operação realizada!");
                mostrarSaldo();
            }
        } catch (NumberFormatException | ArithmeticException ex) {
            System.out.println("Valor inválido. Use até duas casas decimais.");
        }
    }
}
