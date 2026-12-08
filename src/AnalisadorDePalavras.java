import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

/**
 * Desafio 3: contar palavras e ordenar por frequência decrescente.
 * Empates são apresentados em ordem alfabética.
 */
public class AnalisadorDePalavras {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== Analisador de Palavras ===");
            System.out.println("Digite uma frase:");
            String frase = scanner.nextLine()
                    .toLowerCase(Locale.forLanguageTag("pt-BR"));

            // Mantém letras Unicode, inclusive acentos.
            String texto = frase.replaceAll("[^\\p{L}\\p{N}]+", " ").trim();
            if (texto.isEmpty()) {
                System.out.println("Nenhuma palavra encontrada.");
                return;
            }

            Map<String, Integer> frequencias = new HashMap<>();
            Arrays.stream(texto.split("\\s+"))
                    .forEach(palavra -> frequencias.merge(palavra, 1, Integer::sum));

            System.out.println("\nPalavras mais frequentes:");
            frequencias.entrySet().stream()
                    .sorted(Map.Entry.<String, Integer>comparingByValue()
                            .reversed()
                            .thenComparing(Map.Entry.comparingByKey()))
                    .forEach(item -> System.out.printf(
                            "%s: %d%n", item.getKey(), item.getValue()));

            System.out.printf("\nTotal de palavras: %d%n",
                    frequencias.values().stream()
                            .mapToInt(Integer::intValue).sum());
            System.out.println("Palavras distintas: " + frequencias.size());
        }
    }
}
