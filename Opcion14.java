import java.util.Scanner;

public class Opcion14 {

    public static boolean Palindromo(String nombre) {
        nombre = nombre.toLowerCase().trim();
        if (nombre.length() <= 1) {
            return true;
        }
        if (nombre.charAt(0) != nombre.charAt(nombre.length() - 1)) {
            return false;
        }
        return Palindromo(nombre.substring(1, nombre.length() - 1));
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese una palabra: ");
        String texto = sc.nextLine();

        boolean resultado = Palindromo(texto);
        if (resultado) {
            System.out.println("La palabra es palindromo.");
        } else {
            System.out.println("La palabra no es palindromo.");
        }

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}
