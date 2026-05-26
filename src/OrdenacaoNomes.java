import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 * Parte 1 - Tarefa de Coleções
 * Ler nomes separados por vírgula, ordenar em ordem alfabética e imprimir.
 *
 * @author SeuNome
 * @version 1.0
 */
public class OrdenacaoNomes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== PARTE 1 - ORDENAÇÃO DE NOMES ===\n");
        System.out.print("Digite os nomes separados por vírgula: ");
        System.out.println("Exemplo: João, Maria, Pedro, Ana, José\n");

        // Ler a linha inteira
        String entrada = scanner.nextLine();

        // Usar split para separar os nomes por vírgula
        String[] nomesArray = entrada.split(",");

        // Criar uma lista (coleção) para armazenar os nomes
        List<String> listaNomes = new ArrayList<>();

        // Adicionar cada nome à lista (removendo espaços extras)
        for (String nome : nomesArray) {
            listaNomes.add(nome.trim());
        }

        // Ordenar a lista em ordem alfabética
        Collections.sort(listaNomes);

        // Exibir o resultado
        System.out.println("\n=== RESULTADO ===");
        System.out.println("Nomes em ordem alfabética:");

        for (String nome : listaNomes) {
            System.out.println("  - " + nome);
        }

        scanner.close();
    }
}