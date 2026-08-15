import java.util.Scanner;

public class Opcion5 {

    public static int fibonacci(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese la posición de Fibonacci: ");
        int num = sc.nextInt();
        sc.nextLine();

        if (num < 0) {
            System.out.println("Error: Ingrese un número positivo.");
        } else {
            int resultado = fibonacci(num);
            System.out.println("El Fibonacci es: " + resultado);
        }

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}
