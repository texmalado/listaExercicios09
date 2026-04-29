public class App {
    
    //Nome: Rafael Caetano Braga
    //Matricula: 1261937255

    public static void imprimirArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
    public static void main(String[] args) throws Exception {
        int[] num = {10, 20, 30, 40, 50};

        imprimirArray(num);
    }
}
