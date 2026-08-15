import java.util.Scanner;

public class Opcion10 {

    public static int mcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return mcd(b, a % b);
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese el primer número: ");
        int num1 = sc.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int num2 = sc.nextInt();
        sc.nextLine();

        int resultado = mcd(num1, num2);
        System.out.println("El MCD es: " + resultado);

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}
