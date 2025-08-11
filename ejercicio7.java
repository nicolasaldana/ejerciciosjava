import java.util.Scanner;
public class ejercicio7 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántos términos de Fibonacci quieres mostrar? ");
        int N = sc.nextInt();

        int a = 0, b = 1;
        System.out.println("Serie Fibonacci:");
        for (int i = 1; i <= N; i++) {
            System.out.print(a + " ");
            int siguiente = a + b;
            a = b;
            b = siguiente;
        }
        System.out.println();
        sc.close();
    }
    
}
