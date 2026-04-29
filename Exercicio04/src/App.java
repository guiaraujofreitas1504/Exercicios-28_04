//Guilherme Araujo de Freitas
// RA: 1252211622616

public class App {
    public static int contarPares(int[] numeros){
        int contador = 0;
        for (int i = 0; i < numeros.length; i++){
            if (numeros[i] % 2 == 0){
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        int[] entrada1 = {1,2,3,4,5,6};
        System.out.println("Quantidade de pares: " + contarPares(entrada1));
        int[] entrada2 = {1,3,5,7};
        System.out.println("Quantidade de pares: " + contarPares(entrada2));
    }
}
