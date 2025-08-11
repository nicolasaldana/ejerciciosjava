import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);

        System.out.print("Coloca que numero quieres saber si es primo  ");
        Integer primo =scanner.nextInt();
        if(primo <=1){
            System.out.println("el numero "+ primo +" no es primo");
        }else{
            for (int i = 2; i <= Math.sqrt(primo); i++) {
                if (primo % i == 0) {
                    System.out.println("el numero " + primo + " no es primo");
                    return;
                }
            }
            System.out.println("el numero " + primo + " es primo");
        }

        scanner.close();
    }
    }
