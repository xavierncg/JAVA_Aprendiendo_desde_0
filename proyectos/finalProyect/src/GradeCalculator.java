
import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean repeat;
        do{
            System.out.println("Ingrese el nombre del estudiante: ");
            String nombre = scanner.nextLine();
            
            System.out.println("\nIngrese tres calificaciones del estudiante: ");
            System.out.println("\nCalificacion 1: ");
            int nota1 = scanner.nextInt();
            System.out.println("\nCalificacion 2: ");
            int nota2 = scanner.nextInt();
            System.out.println("\nCalificacion 3: ");
            int nota3 = scanner.nextInt();
            
            int sumatoria = nota1 + nota2 + nota3;
            double promedio = sumatoria / 3.0;
            
            System.out.println("\nEl Promedio es :" + promedio);
            
            boolean isAproved = (promedio >= 7.0 || promedio >= 4.0);
            boolean notPassed = (promedio < 4.0 || promedio >= 0);
            
            if (isAproved) {
                System.out.println("El estudiante (" + nombre + ") ha aprobado con un promedio de: (" + promedio + ")");
            }
            else if (notPassed) {
                System.out.println("El estudiante (" + nombre + ") ha reprobado con un promedio de: (" + promedio + ")");
            }
            
            System.out.println("Desea calcular el promedio de otro estudiante? (1.(Si)/2.(No)");
            int opcion = scanner.nextInt();
            repeat = opcion == 1;
            scanner.nextLine();
        }while (repeat);

        System.out.println("\nPrograma Finalizado"); 
        scanner.close();
    }

}
