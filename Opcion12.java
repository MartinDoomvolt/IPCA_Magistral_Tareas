import java.util.Scanner;

public class Opcion12 {

    public static int longitud(String texto) {
        if (texto.equals("")) {
            return 0;
        }
        return 1 + longitud(texto.substring(1));
    }

    public static void ejecutar(Scanner sc) {
        System.out.print("Ingrese una cadena de texto: ");
        String texto = sc.nextLine();

        int resultado = longitud(texto);
        System.out.println("La longitud de la cadena es: " + resultado);

        System.out.println("Presione ENTER para continuar...");
        sc.nextLine();
    }
}
