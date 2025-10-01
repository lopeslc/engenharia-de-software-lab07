import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class DesafioVetorCorreto {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[100];

        // Preenchendo vetor com 100 números aleatórios
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(1000); // números entre 0 e 999
        }

        // Exibir vetor antes da ordenação
        System.out.println("Números sorteados (desordenados):");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // Ordenando vetor em ordem crescente
        Arrays.sort(numeros);

        // Exibir vetor ordenado em ordem crescente
        System.out.println("\nNúmeros ordenados (crescente):");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // Solicitar valor ao usuário
        System.out.print("\nDigite o número que deseja buscar: ");
        int valorBusca = scanner.nextInt();

        // Busca binária correta
        int inicio = 0;
        int fim = numeros.length - 1;
        boolean encontrado = false;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;

            if (numeros[meio] == valorBusca) {
                System.out.println("Número encontrado na posição (índice): " + meio);
                encontrado = true;
                break;
            } else if (numeros[meio] < valorBusca) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }

        if (!encontrado) {
            System.out.println("Número NÃO encontrado no vetor.");
        }

        scanner.close();
    }
}
