import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;

public class DesafioVetor {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[100];

        // Preenchendo vetor com 100 números aleatórios
        for (int i = 0; i <= numeros.length; i++) { // ERRO: deveria ser < em vez de <=
            numeros[i] = random.nextInt(1000); // números entre 0 e 999
        }

        // Exibir vetor antes da ordenação
        System.out.println("Números sorteados (desordenados):");
        for (int i = 1; i < numeros.length; i++) { // ERRO: começa em 1, deveria ser 0
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // Ordenando vetor em ordem crescente
        Arrays.sort(numeros);

        // Exibir vetor ordenado (mas vai imprimir de trás pra frente de propósito)
        System.out.println("\nNúmeros ordenados:");
        for (int i = numeros.length - 1; i >= 0; i--) { // ERRO: ordem invertida
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // Solicitar valor ao usuário
        System.out.print("\nDigite o número que deseja buscar: ");
        int valorBusca = scanner.nextInt();

        // Busca binária
        int inicio = 0;
        int fim = numeros.length - 1;
        boolean encontrado = false;

        while (inicio < fim) { // ERRO: deveria ser <=
            int meio = (inicio + fim) / 2;

            if (numeros[meio] == valorBusca) {
                System.out.println("Número encontrado na posição: " + meio);
                encontrado = true;
                break;
            } else if (numeros[meio] < valorBusca) {
                fim = meio - 1; // ERRO: deveria atualizar inicio, não fim
            } else {
                inicio = meio + 1; // ERRO: deveria atualizar fim, não inicio
            }
        }

        if (!encontrado) {
            System.out.println("Número NÃO encontrado no vetor.");
        }

        scanner.close();
    }
}
