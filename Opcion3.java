import java.util.Scanner;

public class Opcion3 {

    public static int suma(int n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + suma(n / 10);
    }

    public static int multi(int n) {
        if (n == 0) {
            return 1;
        }
        return (n % 10) * multi(n / 10);
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese un número entero positivo: ");
        int num = sc.nextInt();
        sc.nextLine();

        if (num <= 0) {
            System.out.println("Error: Ingrese un entero positivo mayor a 0.");
        } else {
            int suma = suma(num);
            int multiplicacion = multi(num);

            System.out.println("Suma de digitos: " + suma);
            System.out.println("Multiplicacion de digitos: " + multiplicacion);
        }

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}