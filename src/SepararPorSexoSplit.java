import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Classe para separar nomes por sexo usando coleções e método split.
 * Lê nome e sexo no formato "nome,sexo" (ex: João,M) e separa com split.
 *
 * @author Natalia
 * @version 1.0
 */
public class SepararPorSexoSplit {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Coleções para armazenar os grupos
        List<String> grupoMasculino = new ArrayList<>();
        List<String> grupoFeminino = new ArrayList<>();

        System.out.println("=== SEPARADOR DE NOMES POR SEXO (COM SPLIT) ===\n");
        System.out.println("Digite os dados no formato: nome,sexo");
        System.out.println("Exemplo: João,M ou Maria,F");
        System.out.println("Digite 'fim' para encerrar:\n");

        while (true) {
            System.out.print("Digite nome e sexo: ");
            String entrada = scanner.nextLine();

            // Verificar se quer encerrar
            if (entrada.equalsIgnoreCase("fim")) {
                break;
            }

            // Usar split para separar por vírgula
            String[] dados = entrada.split(",");

            // Validar se tem nome e sexo
            if (dados.length != 2) {
                System.out.println(">> Formato inválido! Use: nome,sexo (ex: João,M)\n");
                continue;
            }

            String nome = dados[0].trim();  // remove espaços extras
            String sexo = dados[1].trim();  // remove espaços extras

            // Validar e adicionar na lista correta
            if (sexo.equalsIgnoreCase("M")) {
                grupoMasculino.add(nome);
                System.out.println(">> " + nome + " adicionado ao grupo MASCULINO\n");
            } else if (sexo.equalsIgnoreCase("F")) {
                grupoFeminino.add(nome);
                System.out.println(">> " + nome + " adicionado ao grupo FEMININO\n");
            } else {
                System.out.println(">> Sexo inválido! Use M ou F.\n");
            }
        }

        // Exibir resultados
        System.out.println("\n=== RESULTADO FINAL ===\n");

        System.out.println("GRUPO MASCULINO (" + grupoMasculino.size() + " pessoas):");
        if (grupoMasculino.isEmpty()) {
            System.out.println("  - Nenhum nome no grupo masculino");
        } else {
            for (String nome : grupoMasculino) {
                System.out.println("  - " + nome);
            }
        }

        System.out.println("\nGRUPO FEMININO (" + grupoFeminino.size() + " pessoas):");
        if (grupoFeminino.isEmpty()) {
            System.out.println("  - Nenhum nome no grupo feminino");
        } else {
            for (String nome : grupoFeminino) {
                System.out.println("  - " + nome);
            }
        }

        scanner.close();
    }
}