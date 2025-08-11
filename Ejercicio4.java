import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Coloca un numero para invertir: ");
        int numero = scanner.nextInt();
        int invertido = 0;

        while (numero != 0) {
            invertido = invertido * 10 + numero % 10;
            numero /= 10;
        }

        System.out.println("El numero invertido es: " + invertido);
        scanner.close();
    }
}
