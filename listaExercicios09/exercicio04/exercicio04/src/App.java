public class App {

    // Nome: Rafael Caetano Braga
    // Matrícula: 1261937255
    
    public static int contarPares(int[] numeros) {
        int contador = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {

        int[] numeros = {1, 2, 3, 4, 5, 6};

        int resultado = contarPares(numeros);

        System.out.println("Quantidade de pares: " + resultado);
    }
}