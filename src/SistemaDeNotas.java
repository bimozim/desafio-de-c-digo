import java.util.Locale;
import java.util.Scanner;

/**
 * Desafio 1: calcular a média de quatro notas e verificar a aprovação.
 * Regra didática: média >= 7,0 significa aprovação.
 */
public class SistemaDeNotas {
    private static final int QUANTIDADE_NOTAS = 4;
    private static final double MEDIA_MINIMA = 7.0;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            scanner.useLocale(Locale.US);
            double[] notas = new double[QUANTIDADE_NOTAS];
            double soma = 0;

            System.out.println("=== Sistema de Notas ===");
            for (int i = 0; i < notas.length; i++) {
                notas[i] = lerNota(scanner, i + 1);
                soma += notas[i];
            }

            double media = soma / notas.length;
            String situacao = media >= MEDIA_MINIMA
                    ? "APROVADO" : "REPROVADO";

            System.out.printf(Locale.forLanguageTag("pt-BR"),
                    "Média final: %.2f%n", media);
            System.out.println("Situação: " + situacao);
        }
    }

    // Repete a pergunta até receber um número entre 0 e 10.
    private static double lerNota(Scanner scanner, int numero) {
        while (true) {
            System.out.printf("Digite a %dª nota (0 a 10): ", numero);
            String entrada = scanner.nextLine().trim().replace(',', '.');

            try {
                double nota = Double.parseDouble(entrada);
                if (Double.isFinite(nota) && nota >= 0 && nota <= 10) {
                    return nota;
                }
            } catch (NumberFormatException ignored) {
                // Continua o laço para solicitar outra nota.
            }

            System.out.println("Nota inválida. Tente novamente.");
        }
    }
}
