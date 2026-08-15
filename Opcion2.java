import java.util.Scanner;

public class Opcion2 {

    public static int suma(int n) {
        if (n <= 0) {
            return 0;
        }
        return (2 * n) + suma(n - 1);
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese la cantidad de números pares a sumar: ");
        int cant = sc.nextInt();
        sc.nextLine();

        if (cant <= 0) {
            System.out.println("Error: Ingrese un entero positivo mayor a 0.");
        } else {
            int resultado = suma(cant);
            System.out.println("La suma de los primeros " + cant + " pares es: " + resultado);
        }

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}