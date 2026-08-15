import java.util.Scanner;

public class Opcion7 {

    public static String invertir(String palabra) {
        if (palabra.length() <= 1) {
            return palabra;
        }
        return invertir(palabra.substring(1)) + palabra.charAt(0);
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese una palabra: ");
        String texto = sc.nextLine();

        String resultado = invertir(texto);
        System.out.println("La palabra invertida es: " + resultado);

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}
