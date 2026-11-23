
import java.util.Scanner;

public class NumberCompare {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce el primer numero: ");
        int numero1 = scanner.nextInt();

        System.out.println("Introduce el segundo numero: ");
        int numero2 = scanner.nextInt();

        int suma = numero1 + numero2;
        int resta = numero1 - numero2;

        System.out.println("La suma de los dos numeros: " + (suma));
        System.out.println("La resta de los dos numeros: " + (resta));

        if(numero1 > numero2) {
            System.out.println("El primer numero es mayor que el segundo");
        } else if (numero1 < numero2) {
            System.out.println("El segundo numero es mayor que el primero");
        } else {
            System.out.println("Los dos numeros son iguales");
        }
        System.out.println("Fin del programa");
        scanner.close();
    }

}
