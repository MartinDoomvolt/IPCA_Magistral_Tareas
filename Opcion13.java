import java.util.Scanner;

public class Opcion13 {

    public static String Binario(int n) {
        if (n <= 1) {
            return String.valueOf(n);
        }
        return Binario(n / 2) + (n % 2);
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese un número entero positivo: ");
        int num = sc.nextInt();
        sc.nextLine();

        if (num < 0) {
            System.out.println("Error: Ingrese un entero positivo.");
        } else {
            String resultado = Binario(num);
            System.out.println("El número en binario es: " + resultado);
        }

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}
