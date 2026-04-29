//Guilherme Araujo de Freitas
// RA: 1252211622616

public class App {
    public static int somarArray(int[] num) {
        int soma = 0;
        for (int i = 0; i < num.length; i++) {
            soma = soma + num[i];
        }
        return soma;
    }

    public static void main(String[] args) {
        int[] entrada1 = {1, 2, 3, 4, 5};
        int resultado1 = somarArray(entrada1); 
        
        System.out.println("Soma: " + resultado1);

        int[] entrada2 = {10, 20, 30};
        System.out.println("Soma: " + somarArray(entrada2));
    }
}