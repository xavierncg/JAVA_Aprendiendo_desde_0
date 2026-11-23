package bucles;

public class For {
    public static void main(String[] args) {
        //Buenas prácticas para declarar un bucle for en Java
        final int LIMITE = 10;
        for (int numeroActual = 1; numeroActual <= LIMITE; numeroActual++) {
            System.out.println("Iteración: " + numeroActual);
        }
    }

}
