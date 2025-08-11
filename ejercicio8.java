import java.util.Scanner;
public class ejercicio8 {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contadorPares = 0;
        int contadorImpares = 0;

        System.out.println("Ingresa 10 números:");

        for (int i = 1; i <= 10; i++) {
            int num = sc.nextInt();
            if (num % 2 == 0) {
                contadorPares++;
            } else {
                contadorImpares++;
            }
        }

        System.out.println("Números pares: " + contadorPares);
        System.out.println("Números impares: " + contadorImpares);
        sc.close();
    }
}
