import java.util.Scanner;

public class Opcion8 {

    public static double potencia(double base, int exp) {
        if (exp == 0) {
            return 1;
        }
        if (exp < 0) {
            return 1.0 / potencia(base, -exp);
        }
        return base * potencia(base, exp - 1);
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese la base: ");
        double base = sc.nextDouble();
        System.out.print("Ingrese el exponente: ");
        int exp = sc.nextInt();
        sc.nextLine();

        double resultado = potencia(base, exp);
        System.out.println("El resultado de la potencia es: " + resultado);

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}
