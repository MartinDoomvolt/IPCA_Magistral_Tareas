import java.util.Scanner;

public class Opcion4 {

    public static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return (long) n * factorial(n - 1);
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese un número para calcular su factorial: ");
        int cant = sc.nextInt();
        sc.nextLine();

        if (cant < 0) {
            System.out.println("Error: No existe el factorial de números negativos.");
        } else {
            long resultado = factorial(cant);
            System.out.println("El factorial de " + cant + " es: " + resultado);
        }

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}