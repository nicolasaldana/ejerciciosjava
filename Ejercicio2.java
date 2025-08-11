import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.print("Coloca un numero para saber su longitud: ");
        int numero = scanner.nextInt();
        int longitud = String.valueOf(numero).length();
        System.out.println("La longitud del numero " + numero + " es: " + longitud);
        scanner.close();
    }
}
