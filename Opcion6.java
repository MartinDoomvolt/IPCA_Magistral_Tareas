import java.util.Scanner;

public class Opcion6 {

    public static int invertir(int n, int resto) {
        if (n == 0) {
            return resto;
        }
        return invertir(n / 10, resto * 10 + n % 10);
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese un número entero positivo: ");
        int num = sc.nextInt();
        sc.nextLine();

        if (num < 0) {
            System.out.println("Error: Ingrese un entero positivo.");
        } else {
            int resultado = invertir(num, 0);
            System.out.println("El número invertido es: " + resultado);
        }

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}
