import java.util.Scanner;
    public class Main{
    public static void main (String [] args){
        Scanner sc= new Scanner(System.in);
        int Martin;

        do {
            System.out.println("1.Sumar los números números naturales hasta un valor N dado de forma recursiva.");
            System.out.println("2.Hacer un programa para reportar la suma de N primeros números pares.");
            System.out.println("3.Hacer un programa para ingresar un número y reportar la suma y multiplicación de sus dígitos.");
            System.out.println("4.Factorial de un número");
            System.out.println("5.Fibonacci de un número");
            System.out.println("6.Invertir un numero entero positivo de forma recursiva");
            System.out.println("7.Invertir una palabra de forma recursiva");
            System.out.println("8.Calcula la potencia de numero de forma recursiva, tanto para exponentes negativos como positivos");
            System.out.println("9.Sumar los digitos de una forma recursiva");
            System.out.println("10.MCD Recursivo de dos numeros");
            System.out.println("11.Escriba un método recursivo en Java para encontrar la suma de los dígitos de un entero dado.");
            System.out.println("12.Escriba un método recursivo de Java para encontrar la longitud de una cadena dada.");
            System.out.println("13.Crear una función que obtena el binario de un Numero entero.");
            System.out.println("14.Crear una función recursiva para determinar si una palabra es un palindromo.");
            System.out.println("15.Cree la función reccursiva de las torres de Haoni");
            System.out.println("0.Salir");
            System.out.println("Seleccione una opcion");


            while (!sc.hasNextInt()) {
                System.out.println("Opcion equivocada.");
                System.out.print("Seleccione una opcion: ");
                sc.next();
            }


            Martin = sc.nextInt();
            sc.nextLine();
            switch (Martin) {


                case 1:
                    Opcion1.ejecutar(sc);
                    break;
                case 2:
                    Opcion2.ejecutar(sc);
                    break;
                case 3:
                    Opcion3.ejecutar(sc);
                    break;
                case 4:
                    Opcion4.ejecutar(sc);
                    break;
                case 5:
                    Opcion5.ejecutar(sc);
                    break;
                case 6:
                    Opcion6.ejecutar(sc);
                    break;
                case 7:
                    Opcion7.ejecutar(sc);
                    break;
                case 8:
                    Opcion8.ejecutar(sc);
                    break;
                case 9:
                    Opcion9.ejecutar(sc);
                    break;
                case 10:
                    Opcion10.ejecutar(sc);
                    break;
                case 11:
                    Opcion11.ejecutar(sc);
                    break;
                case 12:
                    Opcion12.ejecutar(sc);
                    break;
                case 13:
                    Opcion13.ejecutar(sc);
                    break;
                case 14:
                    Opcion14.ejecutar(sc);
                    break;
                case 15:
                    Opcion15.ejecutar(sc);
                    break;
                case 0:
                    System.out.println("Fue un gusto mostrale mi tarea");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
                    break;


            }


        } while(Martin !=0);
    }
    }