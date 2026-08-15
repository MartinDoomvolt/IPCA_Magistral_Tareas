import java.util.Scanner;

public class Opcion11 {

    public static int suma(int n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + suma(n / 10);
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese un entero: ");
        int n = sc.nextInt();
        sc.nextLine();

        int resultado = suma(Math.abs(n));
        System.out.println("La suma de sus digitos es: " + resultado);

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}
