import java.util.Scanner;

public class Opcion1 {

    public static int sumar(int n) {
        if (n <= 1) {
            return n;
        }
        return n + sumar(n - 1);
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese la cantidad de números a sumar: ");
        int cant = sc.nextInt();
        sc.nextLine();

        if (cant <= 0) {
            System.out.println("Error: Ingrese un entero positivo mayor a 0.");
        } else {
            int resultado = sumar(cant);
            System.out.println("La suma total es: " + resultado);
        }

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}