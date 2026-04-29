import java.util.Scanner;
public class App {

    // Nome: Rafael Caetano Braga
    // Matrícula: 1261937255

    public static double calcularMedia(int[] numeros) {
        int soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }

        return (double) soma / numeros.length;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantos números? ");
        int tamanho = scanner.nextInt();

        int[] numeros = new int[tamanho];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite os números: ");
            numeros[i] = scanner.nextInt();
        }

        double media = calcularMedia(numeros);

        System.out.printf("Média: %.2f", media);

        scanner.close();
    }
}
