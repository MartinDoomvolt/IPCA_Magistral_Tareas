import java.util.Scanner;

public class Opcion15 {

    public static void Hanoi(int n, char origen, char auxiliar, char destino) {
        if (n == 1) {
            System.out.println("Mover disco 1 de " + origen + " a " + destino);
            return;
        }
        Hanoi(n - 1, origen, destino, auxiliar);
        System.out.println("Mover disco " + n + " de " + origen + " a " + destino);
        Hanoi(n - 1, auxiliar, origen, destino);
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese la cantidad de discos: ");
        int discos = sc.nextInt();
        sc.nextLine();

        if (discos <= 0) {
            System.out.println("Error: Ingrese un número de discos mayor a 0.");
        } else {
            System.out.println("Pasos:");
            Hanoi(discos, 'A', 'B', 'C');
        }

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}
